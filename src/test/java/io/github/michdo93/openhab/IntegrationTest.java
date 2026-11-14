package io.github.michdo93.openhab;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Integration tests against a real openHAB with the example configuration of the book series
 * (item Wohnzimmer_Licht). Skipped without OPENHAB_URL/OPENHAB_TOKEN.
 */
class IntegrationTest {

    static OpenHABClient client;

    @BeforeAll
    static void connect() {
        String url = System.getenv("OPENHAB_URL");
        String token = System.getenv("OPENHAB_TOKEN");
        assumeTrue(url != null && token != null, "OPENHAB_URL/OPENHAB_TOKEN not set");
        client = new OpenHABClient(url, null, null, token);
        assumeTrue(client.isLoggedIn, "openHAB not reachable");
    }

    @Test
    void readAndCommand() {
        Items items = new Items(client);
        Map<String, Object> item = Json.map(items.getItem("Wohnzimmer_Licht"));
        assertEquals("Switch", item.get("type"));
        assertEquals(Map.of("message", "OK"), items.sendCommand("Wohnzimmer_Licht", "ON"));
        assertEquals("Item not found.", Json.error(items.getItem("Gibtsnicht")));
    }

    @Test
    void stateChangedEventArrivesAndCloseEndsLoop() throws Exception {
        Items items = new Items(client);
        items.postUpdate("Wohnzimmer_Licht", "OFF");
        AtomicReference<Object> got = new AtomicReference<>();
        try (SSEConnection stream = new ItemEvents(client).ItemStateChangedEvent("Wohnzimmer_Licht")) {
            assertFalse(stream.isError(), String.valueOf(stream.error()));
            Thread t = new Thread(() -> {
                for (Map<String, Object> e : stream.events()) {
                    got.set(Json.get(e, "payload", "value"));
                    break;
                }
            });
            t.start();
            Thread.sleep(500);
            items.sendCommand("Wohnzimmer_Licht", "ON");
            t.join(10_000);
            assertEquals("ON", got.get());
        }
        // close() from another thread ends a blocked loop
        SSEConnection s = new ItemEvents(client).ItemCommandEvent("Gibtsnicht");
        Thread loop = new Thread(() -> s.events().forEach(e -> { }));
        loop.start();
        Thread.sleep(500);
        s.close();
        loop.join(5_000);
        assertFalse(loop.isAlive());
    }

    @Test
    void stateTracker() {
        Events events = new Events(client);
        try (SSEConnection s = events.initiateStateTracker()) {
            String id = null;
            for (String line : s.lines()) {
                if (line.startsWith("data:")) {
                    id = line.substring(5).trim();   // first message: the connection id
                    break;
                }
            }
            assertNotNull(id);
            assertEquals(Map.of("message", "OK"),
                    events.updateSSEConnectionItems(id, java.util.List.of("Wohnzimmer_Licht")));
        }
    }
}
