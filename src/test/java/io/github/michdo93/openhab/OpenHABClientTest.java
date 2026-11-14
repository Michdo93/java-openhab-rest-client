package io.github.michdo93.openhab;


/**
 * Testanwendung für den openHAB Java REST Client.
 *
 * <p>Konfiguration anpassen:
 * <pre>
 *   URL      = "http://127.0.0.1:8080"
 *   USERNAME = "openhab"
 *   PASSWORD = "habopen"
 * </pre>
 *
 * <p>Ausführen (nach mvn package):
 * <pre>
 *   java -jar target/openhab-rest-client-1.0.0-jar-with-dependencies.jar
 * </pre>
 */
public class OpenHABClientTest {

    // ── Konfiguration ─────────────────────────────────────────────────────────
    private static final String URL      = "https://home.myopenhab.org";
    private static final String USERNAME = "smarthome@informatik.hs-furtwangen.de";
    private static final String PASSWORD = "Hg7&6zhS4";
    private static final String TOKEN    = null; // Alternative: Token statt Basic Auth

    // ── Testvariablen ─────────────────────────────────────────────────────────
    private static final String TEST_ITEM        = "testSwitch";
    private static final String TEST_NUMBER_ITEM = "testNumber";
    private static final String TEST_GROUP       = "Static";
    private static final String TEST_THING_UID   = "astro:sun:b54938fe5c";
    private static final String TEST_LOGGER      = "org.openhab.test.java";
    private static final String TEST_RULE_UID    = "test_color-4";

    // ── Statistik ─────────────────────────────────────────────────────────────
    private static int passed = 0, failed = 0, total = 0;
    

    // ANSI-Farben
    private static final String GREEN  = "\u001B[32m";
    private static final String RED    = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE   = "\u001B[34m";
    private static final String BOLD   = "\u001B[1m";
    private static final String DIM    = "\u001B[2m";
    private static final String RESET  = "\u001B[0m";

    // ── Hilfsmethoden ─────────────────────────────────────────────────────────

    static void header(int num, String name) {
        System.out.printf("%n%s───%s %sTest #%d: %s()%s %s%s%s%n",
                DIM, RESET, BOLD, num, name, RESET,
                DIM, "─".repeat(Math.max(2, 44 - name.length())), RESET);
    }

    static void ok(String label, Object value) {
        String preview = "";
        if (value instanceof String) {
            String trimmed = ((String)value).trim();
            String disp = trimmed.length() > 100 ? trimmed.substring(0, 100) + "..." : trimmed;
            preview = " -> " + disp;
        } else if (value instanceof java.util.Map) {
            preview = " -> " + value;
        } else if (value != null) {
            preview = " -> " + value;
        }
        System.out.printf("  %s✓%s %s%s%s%s%n", GREEN, RESET, label, DIM, preview, RESET);
        passed++;
    }

    static void ok(String label) { ok(label, null); }

    static void fail(String label, Exception e) {
        System.out.printf("  %s✗%s %s: %s%s%s%n", RED, RESET, label, RED, e.getMessage(), RESET);
        failed++;
    }

    static void info(String msg) {
        System.out.printf("  %sℹ%s %s%s%s%n", BLUE, RESET, DIM, msg, RESET);
    }

    @FunctionalInterface
    interface TestFn { void run() throws Exception; }

    static void run(int num, String name, TestFn fn) {
        total++;
        header(num, name);
        try {
            fn.run();
        } catch (Exception e) {
            fail(name, e);
        }
    }

    // ── Main ──────────────────────────────────────────────────────────────────

    public static void main(String[] args) {

        System.out.println();
        System.out.println(BOLD + "╔═══════════════════════════════════════════════════════╗");
        System.out.println(     "║   openhab-rest-client — Java Testanwendung            ║");
        System.out.println(     "╚═══════════════════════════════════════════════════════╝" + RESET);
        System.out.printf("  URL: %s%s%s   Auth: %s%n%n", YELLOW, URL, RESET, TOKEN != null ? "Token" : "Basic");

        // ── Client ────────────────────────────────────────────────────────────
        OpenHABClient client;
        if (TOKEN != null) {
            client = new OpenHABClient(URL, TOKEN);
        } else {
            client = new OpenHABClient(URL, USERNAME, PASSWORD);
        }

        if (!client.isLoggedIn()) {
            System.out.println(RED + BOLD + "Verbindung fehlgeschlagen. URL / Zugangsdaten prüfen." + RESET);
            System.exit(1);
        }
        System.out.printf("  %s✓%s Verbunden  isCloud=%b  isLoggedIn=%b%n%n",
                GREEN, RESET, client.isCloud(), client.isLoggedIn());

        // ════════════════════════════════════════════════════════════════════
        // UUID / Systeminfo
        // ════════════════════════════════════════════════════════════════════

        run(1, "getUUID", () -> {
            Object r = new UUID(client).getUUID();
            ok("UUID", r);
        });

        run(2, "getSystemInfo", () -> {
            Object r = new Systeminfo(client).getSystemInfo();
            ok("systemInfo", r);
        });

        run(3, "getUoMInfo", () -> {
            Object r = new Systeminfo(client).getUoMInfo();
            ok("UoMInfo", r);
        });

        // ════════════════════════════════════════════════════════════════════
        // Items
        // ════════════════════════════════════════════════════════════════════

        Items itemsAPI = new Items(client);

        run(4, "getItems", () -> {
            Object r = itemsAPI.getItems();
            ok("getItems", r);
            if (r instanceof String && ((String)r).trim().startsWith("["))
                info("Items gefunden");
        });

        run(5, "getItems (type=Switch)", () -> {
            Object r = itemsAPI.getItems("Switch", null, ".*", false, null, false, null);
            ok("getItems Switch", r);
        });

        run(6, "getItem", () -> {
            Object r = itemsAPI.getItem(TEST_ITEM);
            ok("getItem " + TEST_ITEM, r);
        });

        run(7, "getItemState", () -> {
            Object r = itemsAPI.getItemState(TEST_ITEM);
            ok("State von " + TEST_ITEM, r);
        });

        run(8, "sendCommand ON", () -> {
            Object r = itemsAPI.sendCommand(TEST_ITEM, "ON");
            ok("sendCommand ON", r);
        });

        run(9, "sendCommand OFF", () -> {
            Object r = itemsAPI.sendCommand(TEST_ITEM, "OFF");
            ok("sendCommand OFF", r);
        });

        run(10, "updateItemState", () -> {
            Object r = itemsAPI.updateItemState(TEST_NUMBER_ITEM, "42");
            ok("updateItemState → 42", r);
        });

        run(11, "postUpdate", () -> {
            Object r = itemsAPI.postUpdate(TEST_NUMBER_ITEM, "100");
            ok("postUpdate → 100", r);
        });

        run(12, "addOrUpdateItem (create)", () -> {
            String json = "{\"type\":\"Switch\",\"name\":\"javaTestSwitch\",\"label\":\"Java Test Switch\",\"groupNames\":[],\"tags\":[]}";
            Object r = itemsAPI.addOrUpdateItem("javaTestSwitch", json);
            ok("addOrUpdateItem", r);
        });

        run(13, "addOrUpdateItems (bulk)", () -> {
            String json = "[{\"type\":\"Number\",\"name\":\"javaTestNumber\",\"label\":\"Java Test Number\"}]";
            Object r = itemsAPI.addOrUpdateItems(json);
            ok("addOrUpdateItems", r);
        });

        run(14, "addTag", () -> {
            Object r = itemsAPI.addTag(TEST_ITEM, "Lighting");
            ok("addTag", r);
        });

        run(15, "removeTag", () -> {
            Object r = itemsAPI.removeTag(TEST_ITEM, "Lighting");
            ok("removeTag", r);
        });

        run(16, "addMetadata", () -> {
            String json = "{\"value\":\"javaValue\",\"config\":{}}";
            Object r = itemsAPI.addMetadata(TEST_ITEM, "javaTestNS", json);
            ok("addMetadata", r);
        });

        run(17, "getMetadataNamespaces", () -> {
            Object r = itemsAPI.getMetadataNamespaces(TEST_ITEM);
            ok("getMetadataNamespaces", r);
        });

        run(18, "removeMetadata", () -> {
            Object r = itemsAPI.removeMetadata(TEST_ITEM, "javaTestNS");
            ok("removeMetadata", r);
        });

        run(19, "addGroupMember", () -> {
            Object r = itemsAPI.addGroupMember(TEST_GROUP, "javaTestNumber");
            ok("addGroupMember", r);
        });

        run(20, "removeGroupMember", () -> {
            Object r = itemsAPI.removeGroupMember(TEST_GROUP, "javaTestNumber");
            ok("removeGroupMember", r);
        });

        run(21, "purgeOrphanedMetadata", () -> {
            Object r = itemsAPI.purgeOrphanedMetadata();
            ok("purgeOrphanedMetadata", r);
        });

        run(22, "deleteItem", () -> {
            itemsAPI.deleteItem("javaTestSwitch");
            itemsAPI.deleteItem("javaTestNumber");
            ok("deleteItem (beide Test-Items gelöscht)");
        });

        // ════════════════════════════════════════════════════════════════════
        // Things
        // ════════════════════════════════════════════════════════════════════

        Things thingsAPI = new Things(client);

        run(23, "getThings", () -> {
            Object r = thingsAPI.getThings();
            ok("getThings", r);
            if (r instanceof String && ((String)r).trim().startsWith("[")) info("Things gefunden");
        });

        run(24, "getThing", () -> {
            Object r = thingsAPI.getThing(TEST_THING_UID);
            ok("getThing " + TEST_THING_UID, r);
        });

        run(25, "getThingStatus", () -> {
            Object r = thingsAPI.getThingStatus(TEST_THING_UID);
            ok("getThingStatus", r);
        });

        run(26, "enableThing / disableThing", () -> {
            thingsAPI.enableThing(TEST_THING_UID);  ok("enableThing");
            thingsAPI.disableThing(TEST_THING_UID); ok("disableThing");
            thingsAPI.enableThing(TEST_THING_UID);  ok("enableThing (wiederherstellen)");
        });

        run(27, "getThingFirmwares", () -> {
            Object r = thingsAPI.getThingFirmwares(TEST_THING_UID);
            ok("getThingFirmwares", r);
        });

        // ════════════════════════════════════════════════════════════════════
        // Rules
        // ════════════════════════════════════════════════════════════════════

        Rules rulesAPI = new Rules(client);

        run(28, "getRules", () -> {
            Object r = rulesAPI.getRules();
            ok("getRules", r);
            if (r instanceof String && ((String)r).trim().startsWith("[")) info("Regeln gefunden");
        });

        run(29, "getRule", () -> {
            Object r = rulesAPI.getRule(TEST_RULE_UID);
            ok("getRule " + TEST_RULE_UID, r);
        });

        run(30, "createRule / enable / disable / runNow / deleteRule", () -> {
            String uid = "javaTestRule_" + System.currentTimeMillis();
            String json = String.format("{\"uid\":\"%s\",\"name\":\"Java Test Rule\",\"description\":\"Created by Java test\",\"triggers\":[],\"conditions\":[],\"actions\":[]}", uid);
            rulesAPI.createRule(json); ok("createRule");
            rulesAPI.enable(uid);      ok("enable");
            rulesAPI.disable(uid);     ok("disable");
            rulesAPI.deleteRule(uid);  ok("deleteRule");
        });

        // ════════════════════════════════════════════════════════════════════
        // Actions
        // ════════════════════════════════════════════════════════════════════

        run(31, "getActions", () -> {
            Object r = new Actions(client).getActions(TEST_THING_UID);
            ok("getActions", r);
            if (r instanceof String && ((String)r).trim().startsWith("[")) info("Aktionen");
        });

        // ════════════════════════════════════════════════════════════════════
        // Addons
        // ════════════════════════════════════════════════════════════════════

        Addons addonsAPI = new Addons(client);
        run(32, "getAddons",          () -> ok("getAddons",         addonsAPI.getAddons()));
        run(33, "getAddonTypes",      () -> ok("getAddonTypes",     addonsAPI.getAddonTypes()));
        run(34, "getAddonSuggestions",() -> ok("getAddonSuggestions", addonsAPI.getAddonSuggestions()));
        run(35, "getAddonServices",   () -> ok("getAddonServices",  addonsAPI.getAddonServices()));

        // ════════════════════════════════════════════════════════════════════
        // Audio
        // ════════════════════════════════════════════════════════════════════

        Audio audioAPI = new Audio(client);
        run(36, "getDefaultSink",   () -> ok("getDefaultSink",   audioAPI.getDefaultSink()));
        run(37, "getDefaultSource", () -> ok("getDefaultSource", audioAPI.getDefaultSource()));
        run(38, "getSinks",         () -> ok("getSinks",         audioAPI.getSinks()));
        run(39, "getSources",       () -> ok("getSources",       audioAPI.getSources()));

        // ════════════════════════════════════════════════════════════════════
        // Logging
        // ════════════════════════════════════════════════════════════════════

        Logging loggingAPI = new Logging(client);
        run(40, "getLoggers", () -> ok("getLoggers", loggingAPI.getLoggers()));
        run(41, "modifyOrAddLogger / getLogger / removeLogger", () -> {
            loggingAPI.modifyOrAddLogger(TEST_LOGGER, "DEBUG"); ok("modifyOrAddLogger");
            ok("getLogger",  loggingAPI.getLogger(TEST_LOGGER));
            loggingAPI.removeLogger(TEST_LOGGER);               ok("removeLogger");
        });

        // ════════════════════════════════════════════════════════════════════
        // Links
        // ════════════════════════════════════════════════════════════════════

        Links linksAPI = new Links(client);
        run(42, "getLinks",      () -> ok("getLinks",      linksAPI.getLinks()));
        run(43, "getOrphanLinks",() -> ok("getOrphanLinks",linksAPI.getOrphanLinks()));

        // ════════════════════════════════════════════════════════════════════
        // ChannelTypes / ThingTypes / ConfigDescriptions
        // ════════════════════════════════════════════════════════════════════

        run(44, "getChannelTypes",      () -> ok("getChannelTypes",      new ChannelTypes(client).getChannelTypes()));
        run(45, "getThingTypes",        () -> ok("getThingTypes",        new ThingTypes(client).getThingTypes()));
        run(46, "getConfigDescriptions",() -> ok("getConfigDescriptions",new ConfigDescriptions(client).getConfigDescriptions()));

        // ════════════════════════════════════════════════════════════════════
        // Persistence / Discovery / Inbox
        // ════════════════════════════════════════════════════════════════════

        run(47, "getServices (Persistence)", () -> ok("Persistence.getServices", new Persistence(client).getServices()));
        run(48, "getDiscoveryBindings",      () -> ok("getDiscoveryBindings",     new Discovery(client).getDiscoveryBindings()));
        run(49, "getDiscoveredThings",       () -> ok("getDiscoveredThings",      new Inbox(client).getDiscoveredThings()));

        // ════════════════════════════════════════════════════════════════════
        // Sitemaps / Tags / Templates / ModuleTypes / ProfileTypes
        // ════════════════════════════════════════════════════════════════════

        run(50, "getSitemaps",    () -> ok("getSitemaps",    new Sitemaps(client).getSitemaps()));
        run(51, "getTags",        () -> ok("getTags",        new Tags(client).getTags()));
        run(52, "getTemplates",   () -> ok("getTemplates",   new Templates(client).getTemplates()));
        run(53, "getModuleTypes", () -> ok("getModuleTypes", new ModuleTypes(client).getModuleTypes()));
        run(54, "getProfileTypes",() -> ok("getProfileTypes",new ProfileTypes(client).getProfileTypes()));

        // ════════════════════════════════════════════════════════════════════
        // Transformations / UI / Services / Iconsets / Auth / Voice
        // ════════════════════════════════════════════════════════════════════

        run(55, "getTransformations",     () -> ok("getTransformations",     new Transformations(client).getTransformations()));
        run(56, "getTransformationServices",()-> ok("getTransformationServices",new Transformations(client).getTransformationServices()));
        run(57, "getUITiles",             () -> ok("getUITiles",             new UI(client).getUITiles()));
        run(58, "getServices",            () -> ok("getServices",            new Services(client).getServices()));
        run(59, "getIconsets",            () -> ok("getIconsets",            new Iconsets(client).getIconsets()));
        run(60, "getAPITokens (Auth)",    () -> ok("getAPITokens",           new Auth(client).getAPITokens()));
        run(61, "getSessions (Auth)",     () -> ok("getSessions",            new Auth(client).getSessions()));
        run(62, "getVoices",             () -> ok("getVoices",              new Voice(client).getVoices()));
        run(63, "getDefaultVoice",       () -> ok("getDefaultVoice",        new Voice(client).getDefaultVoice()));
        run(64, "getInterpreters",       () -> ok("getInterpreters",        new Voice(client).getInterpreters()));

        // ── Zusammenfassung ───────────────────────────────────────────────────
        System.out.printf("%n%s%s%s%n", BOLD, "═".repeat(55), RESET);
        System.out.printf("  Ergebnis: %s Tests   %s%s%s bestanden   %s%s fehlgeschlagen%s%n",
                total,
                GREEN + BOLD, passed, RESET,
                failed > 0 ? RED + BOLD : "", failed, RESET);
        System.out.printf("%s%s%s%n%n", BOLD, "═".repeat(55), RESET);

        System.exit(failed > 0 ? 1 : 0);
    }
}
