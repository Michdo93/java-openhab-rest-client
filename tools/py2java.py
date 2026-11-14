"""
Generates the REST classes of java-openhab-rest-client from python-openhab-rest-client.

The Python library is the reference: every method of a REST class is translated
statement by statement (same endpoint, headers, query parameters, body, status
handling and messages). Only a small, regular subset of Python is supported;
anything else raises an error so that nothing is translated silently wrong.

Java has no keyword arguments. Every method therefore gets
  * the full signature (all parameters in Python order, null = default value),
  * shorter overloads that leave out trailing optional parameters,
  * an overload with a Map of options when there are two or more optional parameters.

Usage: python3 py2java.py <path to python-openhab-rest-client/openhab> <output directory>
"""
import ast
import glob
import json
import os
import sys

PKG = "io.github.michdo93.openhab"
SKIP_FILES = ("Async", "__", "Client", "SSE")

ANN = {"str": "String", "bool": "Boolean", "int": "Integer", "float": "Double",
       "dict": "Map<String, Object>", "list": "List<?>"}
# parameters without annotation: type by name (otherwise by default value, otherwise Object)
NAME_TYPES = {"language": "String", "prefix": "String", "typeFilter": "String",
              "moduleTypeUID": "String", "channelTypeUID": "String", "itemType": "String",
              "summary": "Boolean", "staticDataOnly": "Boolean"}
CLASS_LITERAL = {"String": "String.class", "Boolean": "Boolean.class", "Integer": "Integer.class",
                 "Double": "Double.class"}
# Additional options overloads that keep the first k parameters positional
OPTIONS_FROM = {("Persistence", "getItemPersistenceData"): 2, ("Voice", "listenAndAnswer"): 4}
# Python signature of the module function _openStream in Events.py
OPEN_STREAM_PARAMS = ["client", "topics", "path", "headers", "errors"]


class Unsupported(Exception):
    pass


def jstr(s):
    return json.dumps(s, ensure_ascii=False)


def java_type(arg, default):
    if arg.annotation is not None:
        a = ast.unparse(arg.annotation)
        if a not in ANN:
            raise Unsupported(f"annotation {a}")
        return ANN[a]
    if arg.arg in NAME_TYPES:
        return NAME_TYPES[arg.arg]
    if isinstance(default, ast.Constant):
        v = default.value
        if isinstance(v, bool):
            return "Boolean"
        if isinstance(v, str):
            return "String"
        if isinstance(v, int):
            return "Integer"
    return "Object"


class Method:
    """Signature information of one Python method."""

    def __init__(self, cls, fn):
        self.cls, self.fn, self.name = cls, fn, fn.name
        a = fn.args
        args = a.args[1:]
        defaults = [None] * (len(args) - len(a.defaults)) + list(a.defaults)
        self.params = []  # (name, javaType, defaultNode or None, required)
        for arg, d in zip(args, defaults):
            self.params.append((arg.arg, java_type(arg, d), d, d is None))
        self.private = fn.name.startswith("_")
        self.stream = False  # returns an SSE stream

    @property
    def required(self):
        return [p for p in self.params if p[3]]

    @property
    def optional(self):
        return [p for p in self.params if not p[3]]


def default_literal(node, jt):
    if node is None or (isinstance(node, ast.Constant) and node.value is None):
        return None
    if isinstance(node, ast.Constant):
        v = node.value
        if isinstance(v, bool):
            return "true" if v else "false"
        if isinstance(v, str):
            return jstr(v)
        if isinstance(v, int):
            return f"{v}.0" if jt == "Double" else str(v)
        if isinstance(v, float):
            return repr(v)
    raise Unsupported(f"default {ast.unparse(node)}")


def always_returns(stmts):
    for s in stmts:
        if isinstance(s, (ast.Return, ast.Raise)):
            return True
        if isinstance(s, ast.If) and s.orelse and always_returns(s.body) and always_returns(s.orelse):
            return True
        if isinstance(s, ast.Try) and always_returns(s.body) and \
                all(always_returns(h.body) for h in s.handlers):
            return True
    return False


class Translator:
    def __init__(self, method, methods):
        self.m, self.methods = method, methods
        self.where = f"{method.cls}.{method.name}"
        self.params = {p[0]: p[1] for p in method.params}
        self.renamed = {}

    def fail(self, what):
        raise Unsupported(f"{self.where}: {what}")

    # ------------------------------------------------------------------ expressions
    # Every expression is translated to Java code of static type Object (or boolean for
    # conditions); `cond()` turns any expression into a Java boolean.
    def cond(self, n):
        code, kind = self.expr(n)
        return code if kind == "bool" else f"Py.truthy({code})"

    def obj(self, n):
        return self.expr(n)[0]

    def expr(self, n):
        m = getattr(self, "e_" + type(n).__name__, None)
        if not m:
            self.fail(f"expression {ast.unparse(n)}")
        return m(n)

    def e_Constant(self, n):
        v = n.value
        if v is None:
            return "null", "obj"
        if v is True:
            return "true", "bool"
        if v is False:
            return "false", "bool"
        if isinstance(v, str):
            return jstr(v), "str"
        if isinstance(v, int):
            return str(v), "int"
        return repr(v), "obj"

    def e_Name(self, n):
        if n.id in self.renamed:
            return self.renamed[n.id], "obj"
        if n.id in self.params:
            t = self.params[n.id]
            return n.id, {"String": "str", "Boolean": "obj"}.get(t, "obj")
        return n.id, "obj"

    def e_JoinedStr(self, n):
        parts = []
        for v in n.values:
            if isinstance(v, ast.Constant):
                parts.append(jstr(v.value))
            elif isinstance(v, ast.FormattedValue):
                if v.format_spec is not None or v.conversion != -1:
                    self.fail("format spec")
                parts.append(f"Py.str({self.obj(v.value)})")
        if not parts:
            return '""', "str"
        if not parts[0].startswith('"'):
            parts.insert(0, '""')
        return "(" + " + ".join(parts) + ")", "str"

    def e_Dict(self, n):
        parts = []
        anykey = False
        for k, v in zip(n.keys, n.values):
            if not (isinstance(k, ast.Constant) and isinstance(k.value, (str, int))):
                self.fail(f"dict key {ast.unparse(k) if k else '**'}")
            anykey |= not isinstance(k.value, str)
            parts += [jstr(k.value) if isinstance(k.value, str) else str(k.value), self.obj(v)]
        return f"Py.{'dictAny' if anykey else 'dict'}({', '.join(parts)})", "obj"

    def e_List(self, n):
        return f"Py.list({', '.join(self.obj(e) for e in n.elts)})", "obj"

    e_Tuple = e_List

    def e_Subscript(self, n):
        if isinstance(n.slice, ast.Slice):
            self.fail("slice")
        return f"Py.get({self.obj(n.value)}, {self.obj(n.slice)})", "obj"

    def e_Attribute(self, n):
        src = ast.unparse(n)
        if src == "err.response.status_code":
            return "err.status", "int"
        if src == "self.client":
            return "this.client", "obj"
        self.fail(f"attribute {src}")

    def e_BoolOp(self, n):
        fn = "Py.and" if isinstance(n.op, ast.And) else "Py.or"
        vals = [self.obj(v) for v in n.values]
        out = vals[-1]
        for v in reversed(vals[:-1]):
            out = f"{fn}({v}, {out})"
        return out, "obj"

    def e_UnaryOp(self, n):
        if isinstance(n.op, ast.Not):
            return f"!{self.cond(n.operand)}", "bool"
        if isinstance(n.op, ast.USub) and isinstance(n.operand, ast.Constant):
            return f"-{n.operand.value}", "int"
        self.fail(ast.unparse(n))

    def e_IfExp(self, n):
        return f"({self.cond(n.test)} ? (Object) {self.obj(n.body)} : (Object) {self.obj(n.orelse)})", "obj"

    def e_Compare(self, n):
        if len(n.ops) != 1:
            self.fail(ast.unparse(n))
        op, L, R = n.ops[0], n.left, n.comparators[0]
        lc, rc = self.obj(L), self.obj(R)
        if isinstance(op, ast.Is):
            return f"({lc} == {rc})", "bool"
        if isinstance(op, ast.IsNot):
            return f"({lc} != {rc})", "bool"
        if isinstance(op, ast.Eq):
            return f"Py.eq({lc}, {rc})", "bool"
        if isinstance(op, ast.NotEq):
            return f"!Py.eq({lc}, {rc})", "bool"
        if isinstance(op, ast.In):
            return f"Py.contains({rc}, {lc})", "bool"
        if isinstance(op, ast.NotIn):
            return f"!Py.contains({rc}, {lc})", "bool"
        sym = {ast.Lt: "<", ast.Gt: ">", ast.LtE: "<=", ast.GtE: ">="}[type(op)]
        return f"(Py.cmp({lc}, {rc}) {sym} 0)", "bool"

    def e_DictComp(self, n):
        src = ast.unparse(n)
        gen = n.generators[0]
        if (len(n.generators) == 1 and ast.unparse(gen.iter).endswith(".items()")
                and len(gen.ifs) == 1 and ast.unparse(n.key) == ast.unparse(gen.target.elts[0])
                and ast.unparse(n.value) == ast.unparse(gen.target.elts[1])
                and ast.unparse(gen.ifs[0]) == f"{gen.target.elts[1].id} is not None"):
            return f"Py.withoutNone({self.obj(gen.iter.func.value)})", "obj"
        self.fail(f"dict comprehension {src}")

    def call_args(self, target, n):
        """Maps positional and keyword arguments of a Python call onto a parameter list."""
        names = [p[0] for p in target]
        vals = [None] * len(names)
        for i, a in enumerate(n.args):
            vals[i] = a
        for k in n.keywords:
            if k.arg not in names:
                self.fail(f"keyword {k.arg}")
            vals[names.index(k.arg)] = k.value
        return vals

    def e_Call(self, n):
        f = n.func
        src = ast.unparse(f)
        # self.client.<verb>(...)
        if isinstance(f, ast.Attribute) and ast.unparse(f.value) == "self.client":
            verb = f.attr
            kw = {k.arg: k.value for k in n.keywords}
            path = n.args[0] if n.args else kw.pop("endpoint")
            pc, pk = self.expr(path)
            pc = pc if pk == "str" else f"Py.str({pc})"
            h = f"Py.m({self.obj(kw['headers'])})" if "headers" in kw else "null"
            prm = f"Py.m({self.obj(kw['params'])})" if "params" in kw else "null"
            data = self.obj(kw["data"]) if "data" in kw else "null"
            if verb == "get":
                return f"this.client.get({pc}, {h}, {prm})", "obj"
            if verb in ("post", "put", "delete"):
                return f"this.client.{verb}({pc}, {h}, {data}, {prm})", "obj"
            if verb == "executeSSE":
                return f"this.client.executeSSE({pc}, {h}, {prm})", "stream"
            self.fail(f"client.{verb}")
        if src == "client.executeSSE":
            self.fail("client.executeSSE outside a class")
        # self.<method>(...)
        if isinstance(f, ast.Attribute) and isinstance(f.value, ast.Name) and f.value.id == "self":
            target = self.methods.get(f.attr)
            if target is None:
                self.fail(f"unknown method self.{f.attr}")
            vals = self.call_args(target.params, n)
            args = []
            for (pname, jt, d, req), v in zip(target.params, vals):
                if v is None:
                    args.append("null")
                    continue
                code, kind = self.expr(v)
                if jt == "Object" or (jt == "String" and kind == "str") or code == "null":
                    args.append(code)
                elif kind == "bool" and jt == "Boolean":
                    args.append(code)
                elif kind == "int" and jt == "Integer":
                    args.append(code)
                elif jt.startswith("Map"):
                    args.append(f"Py.m({code})")
                else:
                    args.append(f"({jt}) {code}")
            kind = "stream" if target.stream else "obj"
            return f"this.{f.attr}({', '.join(args)})", kind
        if isinstance(f, ast.Name):
            name = f.id
            args = [self.obj(a) for a in n.args]
            if name == "str":
                return f"Py.str({args[0]})", "str"
            if name == "isinstance":
                t = ast.unparse(n.args[1])
                fn = {"StatusResponse": "isStatus", "dict": "isDict", "list": "isList",
                      "(list, tuple)": "isList", "str": "isStr", "bool": "isBool"}.get(t)
                if not fn:
                    self.fail(f"isinstance {t}")
                return f"Py.{fn}({args[0]})", "bool"
            if name == "quote":
                safe = {k.arg: k.value for k in n.keywords}.get("safe")
                if safe is not None and isinstance(safe, ast.Constant) and safe.value == "":
                    return f"Py.quoteAll({args[0]})", "str"
                if n.keywords and safe is None:
                    self.fail("quote keywords")
                return f"Py.quote({args[0]})", "str"
            if name == "urlencode":
                return f"Py.urlencode({args[0]})", "str"
            if name == "dict":
                return f"Py.copy({args[0]})", "obj"
            if name == "len":
                return f"Py.len({args[0]})", "int"
            if name == "_openStream":
                vals = self.call_args([(p, None, None, None) for p in OPEN_STREAM_PARAMS], n)
                a = [self.obj(v) if v is not None else "null" for v in vals]
                a[0] = "this.client"
                return f"Py.openStream({', '.join(a)})", "stream"
            self.fail(f"call {name}")
        if isinstance(f, ast.Attribute):
            a = f.attr
            args = [self.obj(x) for x in n.args]
            vsrc = ast.unparse(f.value)
            obj = None if vsrc in ("json", "urllib.parse") else self.obj(f.value)
            if vsrc == "json" and a == "dumps":
                return f"Py.dumps({args[0]})", "str"
            if vsrc == "urllib.parse" and a == "quote":
                safe = {k.arg: k.value for k in n.keywords}.get("safe")
                if safe is not None and isinstance(safe, ast.Constant) and safe.value == "":
                    return f"Py.quoteAll({args[0]})", "str"
                return f"Py.quote({args[0]})", "str"
            if a == "get":
                return f"Py.getOr({obj}, {args[0]}, {args[1] if len(args) > 1 else 'null'})", "obj"
            if a == "lower":
                return f"Py.lower({obj})", "str"
            if a == "strip":
                return f"Py.strip({obj})", "str"
            if a == "rstrip":
                return f"Py.rstrip({obj}, {args[0]})", "str"
            if a == "split":
                return f"Py.split({obj}, {args[0]})", "obj"
            if a == "join":
                return f"Py.join({obj}, {args[0]})", "str"
        self.fail(f"call {ast.unparse(n)}")

    # ------------------------------------------------------------------ statements
    def block(self, stmts, ind):
        out = []
        for s in stmts:
            out += self.stmt(s, ind)
            if always_returns([s]):
                break  # the rest is dead code (Java would reject it)
        return out

    def ret(self, value):
        if value is None:
            return "null"
        code, kind = self.expr(value)
        if self.m.stream and kind != "stream":
            return f"Py.stream({code})"
        return code

    def stmt(self, s, ind):
        p = "    " * ind
        if isinstance(s, ast.Expr) and isinstance(s.value, ast.Constant):
            return []  # docstring
        if isinstance(s, ast.Expr) and isinstance(s.value, ast.Call):
            return [p + self.obj(s.value) + ";"]
        if isinstance(s, ast.Return):
            return [p + "return " + self.ret(s.value) + ";"]
        if isinstance(s, ast.Assign):
            if len(s.targets) != 1:
                self.fail("multiple assignment")
            t = s.targets[0]
            if isinstance(t, ast.Name):
                name = self.renamed.get(t.id, t.id)
                return [f"{p}{name} = {self.obj(s.value)};"]
            if isinstance(t, ast.Subscript):
                return [f"{p}Py.set({self.obj(t.value)}, {self.obj(t.slice)}, {self.obj(s.value)});"]
            self.fail(f"assignment to {ast.unparse(t)}")
        if isinstance(s, ast.If):
            out = [f"{p}if ({self.cond(s.test)}) {{"] + self.block(s.body, ind + 1)
            orelse = s.orelse
            while len(orelse) == 1 and isinstance(orelse[0], ast.If):
                e = orelse[0]
                out += [f"{p}}} else if ({self.cond(e.test)}) {{"] + self.block(e.body, ind + 1)
                orelse = e.orelse
            if orelse:
                out += [f"{p}}} else {{"] + self.block(orelse, ind + 1)
            return out + [p + "}"]
        if isinstance(s, ast.For):
            it = self.obj(s.iter.func.value) if ast.unparse(s.iter).endswith(".items()") else None
            if it is not None and isinstance(s.target, ast.Tuple):
                k, v = (e.id for e in s.target.elts)
                out = [f"{p}for (Map.Entry<?, ?> entry_ : ((Map<?, ?>) {it}).entrySet()) {{",
                       f"{p}    {k} = entry_.getKey();", f"{p}    {v} = entry_.getValue();"]
            elif isinstance(s.target, ast.Name):
                out = [f"{p}for (Object loop_ : Py.iter({self.obj(s.iter)})) {{",
                       f"{p}    {s.target.id} = loop_;"]
            else:
                self.fail("for loop")
            return out + self.block(s.body, ind + 1) + [p + "}"]
        if isinstance(s, ast.Try):
            if s.orelse or s.finalbody:
                self.fail("try/else/finally")
            out = [p + "try {"] + self.block(s.body, ind + 1)
            http = req = None
            for h in s.handlers:
                t = ast.unparse(h.type)
                if t.endswith("HTTPError"):
                    http = h
                elif t.endswith("RequestException"):
                    req = h
                else:
                    self.fail(f"except {t}")
            if http:
                out += [p + "} catch (OpenHABHTTPError err) {"] + self.block(http.body, ind + 1)
            if req:
                out += [p + "} catch (OpenHABRequestException err) {"] + self.block(req.body, ind + 1)
            return out + [p + "}"]
        if isinstance(s, ast.Pass):
            return []
        self.fail(f"statement {type(s).__name__}: {ast.unparse(s)[:80]}")


# ---------------------------------------------------------------------- code generation
def returns_stream(fn, methods):
    for n in ast.walk(fn):
        if isinstance(n, ast.Return) and isinstance(n.value, ast.Call):
            src = ast.unparse(n.value.func)
            if src in ("_openStream", "self.client.executeSSE", "client.executeSSE"):
                return True
            if src.startswith("self.") and src[5:] in methods and methods[src[5:]].stream:
                return True
    return False


def javadoc(fn, ind, extra=None):
    doc = ast.get_docstring(fn) or ""
    p = "    " * ind
    lines = []
    for l in doc.splitlines():
        l = l.rstrip().replace("*/", "* /").replace("<", "&lt;").replace(">", "&gt;")
        l = l.replace(":param ", "@param ").replace(":return:", "@return")
        lines.append(l)
    if extra:
        lines += [""] + extra
    while lines and not lines[-1]:
        lines.pop()
    if not lines:
        return []
    return [p + "/**"] + [p + (" * " + l if l else " *") for l in lines] + [p + " */"]


def param_list(params):
    return ", ".join(f"{t} {n}" for n, t, _, _ in params)


def method_code(m, methods):
    tr = Translator(m, methods)
    fn = m.fn
    assigned = {t.id for n in ast.walk(fn) if isinstance(n, ast.Assign)
                for t in n.targets if isinstance(t, ast.Name)}
    assigned |= {n.target.id for n in ast.walk(fn) if isinstance(n, ast.For) and isinstance(n.target, ast.Name)}
    assigned |= {e.id for n in ast.walk(fn) if isinstance(n, ast.For) and isinstance(n.target, ast.Tuple)
                 for e in n.target.elts}
    params = [p[0] for p in m.params]
    for name in sorted(assigned & set(params)):
        tr.renamed[name] = name + "_"
    locals_ = sorted(assigned - set(params))
    body = []
    for n, t, d, req in m.params:
        lit = default_literal(d, t) if not req else None
        if lit is not None:
            body.append(f"        if ({n} == null) {{")
            body.append(f"            {n} = {lit};")
            body.append("        }")
    for name in sorted(tr.renamed):
        body.append(f"        Object {tr.renamed[name]} = {name};")
    if locals_:
        body.append("        Object " + ", ".join(f"{v} = null" for v in locals_) + ";")
    body += tr.block(fn.body, 2)
    if not always_returns(fn.body):
        body.append("        return null;")
    rtype = "SSEConnection" if m.stream else "Object"
    vis = "private" if m.private else "public"
    out = javadoc(fn, 1)
    out.append(f"    {vis} {rtype} {m.name}({param_list(m.params)}) {{")
    out += body
    out.append("    }")
    return out


def overloads(m):
    """Shorter overloads and the options overload of a public method."""
    if m.private:
        return [], []
    out, sigs = [], []
    rtype = "SSEConnection" if m.stream else "Object"
    req, opt = m.required, m.optional
    allp = m.params
    for k in range(len(req), len(allp)):
        head = allp[:k]
        args = [n for n, _, _, _ in head] + ["null"] * (len(allp) - k)
        out.append("")
        out.append(f"    /** Like {{@link #{m.name}({', '.join(t.split('<')[0] for _, t, _, _ in allp)})}} "
                   f"with default values for the remaining parameters. */")
        out.append(f"    public {rtype} {m.name}({param_list(head)}) {{")
        out.append(f"        return {m.name}({', '.join(args)});")
        out.append("    }")
        sigs.append(head)
    variants = [len(req)]
    if (m.cls, m.name) in OPTIONS_FROM:
        variants.append(OPTIONS_FROM[(m.cls, m.name)])
    for k in variants:
        head, rest = allp[:k], allp[k:]
        if len(rest) < 2 or rest[0][1] in ("Object", "Map<String, Object>", "List<?>"):
            continue
        names = [n for n, _, _, _ in rest]
        out.append("")
        out.append("    /**")
        out.append(f"     * Like {{@link #{m.name}({', '.join(t.split('<')[0] for _, t, _, _ in allp)})}}, "
                   f"the optional parameters given by name,")
        out.append(f"     * e.g. {{@code Map.of(\"{names[0]}\", …)}}. Allowed: {', '.join(names)}.")
        out.append("     */")
        out.append(f"    public {rtype} {m.name}({param_list(head)}{', ' if head else ''}Map<String, ?> options) {{")
        out.append(f"        Py.checkOptions(options, \"{m.name}\", {', '.join(jstr(x) for x in names)});")
        args = [n for n, _, _, _ in head]
        for n, t, d, r in rest:
            if t in CLASS_LITERAL:
                args.append(f"Py.opt(options, {jstr(n)}, {CLASS_LITERAL[t]})")
            else:
                args.append(f"({t}) options.get({jstr(n)})")
        out.append(f"        return {m.name}({', '.join(args)});")
        out.append("    }")
        sigs.append(head + [("options", "Map<String, ?>", None, True)])
    return out, sigs


def async_class(name, methods):
    out = [f"package {PKG};", "",
           "import java.util.List;", "import java.util.Map;",
           "import java.util.concurrent.CompletableFuture;", "",
           "/**",
           f" * Asynchronous variant of {{@link {name}}}: every method runs in the background and",
           " * returns a {@link CompletableFuture} (the counterpart of the Async classes in the Python library).",
           " */",
           f"public class Async{name} {{", "",
           f"    private final {name} sync;", "    private final OpenHABClient client;", "",
           f"    public Async{name}(OpenHABClient client) {{",
           "        this.client = client;",
           f"        this.sync = new {name}(client);",
           "    }"]
    for m in methods:
        if m.private:
            continue
        rtype = "SSEConnection" if m.stream else "Object"
        sigs = [m.params] + overloads(m)[1]
        for sig in sigs:
            out.append("")
            out.append(f"    /** See {{@link {name}#{m.name}}}. */")
            out.append(f"    public CompletableFuture<{rtype}> {m.name}({param_list(sig)}) {{")
            out.append(f"        return CompletableFuture.supplyAsync(() -> sync.{m.name}("
                       f"{', '.join(n for n, _, _, _ in sig)}), Background.EXECUTOR);")
            out.append("    }")
    out.append("}")
    return out


def translate_file(path, outdir):
    tree = ast.parse(open(path, encoding="utf-8").read())
    names = []
    for c in tree.body:
        if not isinstance(c, ast.ClassDef):
            continue
        fns = [fn for fn in c.body if isinstance(fn, ast.FunctionDef) and fn.name != "__init__"]
        methods = {}
        for fn in fns:
            methods[fn.name] = Method(c.name, fn)
        # stream detection may depend on other methods (two passes)
        for _ in range(2):
            for m in methods.values():
                m.stream = returns_stream(m.fn, methods)
        out = [f"package {PKG};", "",
               "import java.util.List;", "import java.util.Map;", ""]
        cdoc = ast.get_docstring(c)
        out += ["/**"]
        if cdoc:
            out += [" * " + l if l.strip() else " *" for l in cdoc.strip().splitlines()]
            out += [" *"]
        out += [f" * <p>Generated from {os.path.basename(path)} of python-openhab-rest-client"
                " (tools/py2java.py).", " */",
                '@SuppressWarnings({"unused", "unchecked"})',
                f"public class {c.name} {{", "",
                "    private final OpenHABClient client;", "",
                "    /**", f"     * Initializes the {c.name} class with an OpenHABClient object.", "     *",
                "     * @param client an instance of OpenHABClient that is used for REST-API communication",
                "     */",
                f"    public {c.name}(OpenHABClient client) {{",
                "        this.client = client;", "    }"]
        for m in methods.values():
            out.append("")
            out += method_code(m, methods)
            out += overloads(m)[0]
        out.append("}")
        with open(os.path.join(outdir, c.name + ".java"), "w", encoding="utf-8") as f:
            f.write("\n".join(out) + "\n")
        with open(os.path.join(outdir, "Async" + c.name + ".java"), "w", encoding="utf-8") as f:
            f.write("\n".join(async_class(c.name, list(methods.values()))) + "\n")
        names.append(c.name)
    return names


def main():
    src, outdir = sys.argv[1], sys.argv[2]
    files = sorted(f for f in glob.glob(os.path.join(src, "*.py"))
                   if not os.path.basename(f).startswith(SKIP_FILES))
    names = []
    errors = []
    for f in files:
        try:
            names += translate_file(f, outdir)
        except Unsupported as e:
            errors.append(str(e))
    for e in errors:
        print("UNSUPPORTED:", e, file=sys.stderr)
    print(f"{len(names)} classes: {', '.join(names)}", file=sys.stderr)
    sys.exit(1 if errors else 0)


if __name__ == "__main__":
    main()
