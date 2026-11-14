package io.github.michdo93.openhab;

import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Unit tests against a local HTTP server that echoes what it receives (no openHAB needed). */
class UnitTest {

    static HttpServer server;
    static String base;

    @BeforeAll
    static void start() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", ex -> {
            String path = ex.getRequestURI().getRawPath();
            String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            byte[] out;
            int status = 200;
            String type = "application/json";
            if (path.contains("notfound")) {
                status = 404;
                out = "{\"error\":{\"message\":\"Item gibtsnicht does not exist!\",\"http-code\":404}}"
                        .getBytes(StandardCharsets.UTF_8);
            } else if (path.startsWith("/rest/empty")) {
                status = 201;
                ex.getResponseHeaders().add("Location", "http://x/rest/rules/neu");
                out = new byte[0];
            } else if (path.startsWith("/rest/text")) {
                type = "text/plain";
                out = "21.5 °C".getBytes(StandardCharsets.UTF_8);
            } else if (path.startsWith("/rest/events")) {
                type = "text/event-stream";
                out = ("event: message\ndata: {\"topic\":\"openhab/items/A/statechanged\","
                        + "\"payload\":\"{\\\"value\\\":\\\"ON\\\"}\",\"type\":\"ItemStateChangedEvent\"}\n\n"
                        + "data: {\"type\":\"ALIVE\",\"interval\":10}\n\n").getBytes(StandardCharsets.UTF_8);
            } else {
                Map<String, Object> echo = new java.util.LinkedHashMap<>();
                echo.put("method", ex.getRequestMethod());
                echo.put("path", path);
                echo.put("query", ex.getRequestURI().getRawQuery());
                echo.put("auth", ex.getRequestHeaders().getFirst("Authorization"));
                echo.put("contentType", ex.getRequestHeaders().getFirst("Content-Type"));
                echo.put("body", body);
                out = Json.stringify(echo).getBytes(StandardCharsets.UTF_8);
            }
            ex.getResponseHeaders().add("Content-Type", type);
            ex.sendResponseHeaders(status, out.length == 0 ? -1 : out.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(out);
            }
        });
        server.start();
        base = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @AfterAll
    static void stop() {
        server.stop(0);
    }

    @Test
    void jsonRoundTrip() {
        Object v = Json.parse("{\"a\":[1,2.5,\"x\\u00e4\",true,null],\"b\":{}}");
        assertEquals("{\"a\":[1,2.5,\"xä\",true,null],\"b\":{}}", Json.stringify(v));
        assertEquals(2.5, Json.get(v, "a", 1));
        assertEquals("xä", Json.str(v, "a", -3));
    }

    @Test
    void tokenAndBasicAuth() {
        OpenHABClient t = new OpenHABClient(base, null, null, "oh.test.123");
        assertEquals("Bearer oh.test.123", Json.str(t.get("/echo"), "auth"));
        OpenHABClient b = new OpenHABClient(base + "/", "admin", "pässwörd");
        String auth = Json.str(b.get("/echo"), "auth");
        assertEquals("admin:pässwörd", new String(Base64.getDecoder().decode(auth.substring(6)),
                StandardCharsets.UTF_8));
    }

    @Test
    void sendCommandIsPlainText() {
        OpenHABClient c = new OpenHABClient(base);
        Object r = new Items(c).sendCommand("Wohnzimmer_Dimmer", "30");
        // the echo server answers with JSON -> the library hands it through unchanged
        assertEquals("POST", Json.str(r, "method"));
        assertEquals("/rest/items/Wohnzimmer_Dimmer", Json.str(r, "path"));
        assertEquals("30", Json.str(r, "body"));
        assertTrue(Json.str(r, "contentType").startsWith("text/plain"));
    }

    @Test
    void hashInUidIsEncoded() {
        OpenHABClient c = new OpenHABClient(base);
        Object r = new Links(c).getLink("Item", "astro:sun:home:rise#start");
        assertEquals("/rest/links/Item/astro%3Asun%3Ahome%3Arise%23start", Json.str(r, "path"));
    }

    @Test
    void formBodyIsUrlencoded() {
        OpenHABClient c = new OpenHABClient(base);
        Object r = c.post("/auth/logout", Map.of("Content-Type", "application/x-www-form-urlencoded"),
                Map.of("refresh_token", "r t"), null);
        assertEquals("refresh_token=r+t", Json.str(r, "body"));
    }

    @Test
    void errorsAreObjectsNotExceptions() {
        OpenHABClient c = new OpenHABClient(base);
        assertThrows(OpenHABHTTPError.class, () -> c.get("/notfound"));
        Object r = new Items(c).getItem("notfound");
        assertTrue(Json.isError(r));
        Object down = new Items(new OpenHABClient("http://127.0.0.1:9", null, null, null, 2)).getItems();
        assertTrue(Json.error(down).startsWith("Request error:"), Json.error(down));
    }

    @Test
    void emptyBodyGivesStatusResponse() {
        OpenHABClient c = new OpenHABClient(base);
        Object r = c.post("/empty", "x");
        assertTrue(r instanceof StatusResponse);
        assertEquals(201, ((StatusResponse) r).status());
        assertEquals("http://x/rest/rules/neu", ((StatusResponse) r).get("location"));
        assertFalse(Json.isError(r));
        assertEquals("21.5 °C", c.get("/text"));
    }

    @Test
    void optionsOverload() {
        OpenHABClient c = new OpenHABClient(base);
        Object r = new Items(c).getItems(Map.of("tags", "Light", "fields", "name,state"));
        assertTrue(Json.str(r, "query").contains("tags=Light"), Json.str(r, "query"));
        assertTrue(Json.str(r, "query").contains("fields=name%2Cstate"), Json.str(r, "query"));
        assertThrows(IllegalArgumentException.class, () -> new Items(c).getItems(Map.of("tag", "x")));
    }

    @Test
    void eventStream() {
        OpenHABClient c = new OpenHABClient(base);
        try (SSEConnection s = new ItemEvents(c).ItemStateChangedEvent()) {
            assertFalse(s.isError());
            List<Map<String, Object>> events = new java.util.ArrayList<>();
            s.events().forEach(events::add);
            assertEquals(1, events.size());
            assertEquals("ON", Json.get(events.get(0), "payload", "value"));
        }
        try (SSEConnection s = new Events(c).getEvents()) {
            int n = 0;
            for (Map<String, Object> e : s.events(true)) {
                n++;
            }
            assertEquals(2, n);
        }
        SSEConnection bad = new Sitemaps(c).getSitemapEvents("x", "notfound", "notfound");
        assertTrue(bad.isError() || bad.isOpen());
    }

    @Test
    void asyncClasses() throws Exception {
        OpenHABClient c = new OpenHABClient(base);
        Object r = new AsyncItems(c).getItem("Wohnzimmer_Licht").get();
        assertEquals("/rest/items/Wohnzimmer_Licht", Json.str(r, "path"));
    }
}
