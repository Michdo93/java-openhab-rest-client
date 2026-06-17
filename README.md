# java-openhab-rest-client

Java client library for the [openHAB REST API](https://www.openhab.org/docs/configuration/restdocs.html).
Mirrors the [python-openhab-rest-client](https://github.com/Michdo93/python-openhab-rest-client) API surface.

**Zero external dependencies** — uses only `java.net.HttpURLConnection` (Java 11+).

## Installation

### JitPack (recommended – no setup required)

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.Michdo93</groupId>
    <artifactId>java-openhab-rest-client</artifactId>
    <version>v1.0.0</version>
</dependency>
```

### JAR (manual)

Download `openhab-rest-client-1.0.0.jar` from [Releases](https://github.com/Michdo93/java-openhab-rest-client/releases)
and add it to your build path.

## Quick Start

```java
import io.github.michdo93.openhab.*;

// Basic Auth
OpenHABClient client = new OpenHABClient("http://192.168.1.100:8080", "openhab", "habopen");

// Token Auth
// OpenHABClient client = new OpenHABClient("http://192.168.1.100:8080", "oh.openhab.xxx");

Items items = new Items(client);
System.out.println(items.getItems());
items.sendCommand("LivingRoomLight", "ON");

// SSE
ItemEvents events = new ItemEvents(client);
try (SSEConnection sse = events.ItemStateChangedEvent("LivingRoomLight")) {
    for (String data : sse) {
        System.out.println("Event: " + data);
    }
}
```

## Available Classes

| Class | openHAB REST endpoint |
|---|---|
| `OpenHABClient` | Core HTTP engine |
| `SSEConnection` | SSE stream wrapper |
| `Items` | `/rest/items` |
| `Things` | `/rest/things` |
| `Rules` | `/rest/rules` |
| `Events` | `/rest/events` |
| `ItemEvents` | `/rest/events?topics=openhab/items/…` |
| `UUID` | `/rest/uuid` |
| `Systeminfo` | `/rest/systeminfo` |
| `Actions` | `/rest/actions` |
| `Addons` | `/rest/addons` |
| `Audio` | `/rest/audio` |
| `Auth` | `/rest/auth` |
| `ChannelTypes` | `/rest/channel-types` |
| `ConfigDescriptions` | `/rest/config-descriptions` |
| `Discovery` | `/rest/discovery` |
| `Iconsets` | `/rest/iconsets` |
| `Inbox` | `/rest/inbox` |
| `Links` | `/rest/links` |
| `Logging` | `/rest/logging` |
| `ModuleTypes` | `/rest/module-types` |
| `Persistence` | `/rest/persistence` |
| `ProfileTypes` | `/rest/profile-types` |
| `Services` | `/rest/services` |
| `Sitemaps` | `/rest/sitemaps` |
| `Tags` | `/rest/tags` |
| `Templates` | `/rest/templates` |
| `ThingTypes` | `/rest/thing-types` |
| `Transformations` | `/rest/transformations` |
| `UI` | `/rest/ui` |
| `Voice` | `/rest/voice` |

## Build

```bash
mvn package -DskipTests
# → target/openhab-rest-client-1.0.0.jar
```

## License

MIT © [Michael Dörflinger](https://github.com/Michdo93)
