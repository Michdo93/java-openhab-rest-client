# java-openhab-rest-client

Java client for the [openHAB](https://www.openhab.org/) REST API – with the **same classes, methods,
parameters and results** as [python-openhab-rest-client](https://github.com/Michdo93/python-openhab-rest-client)
and the other libraries of the family
([openHAB-REST-API-Client-Libraries](https://github.com/Michdo93/openHAB-REST-API-Client-Libraries)).

- Java 11 or newer, **no external dependencies** (`java.net.http` and a built-in JSON parser)
- 33 REST classes (Items, Things, Rules, Persistence, Sitemaps, Voice, …) plus `Async…` variants
- Server-Sent Events as an `Iterable` that can be closed from any thread
- errors as `{"error": "..."}` instead of exceptions – exactly like the Python library

## Installation

The library is served by [JitPack](https://jitpack.io/#Michdo93/java-openhab-rest-client).

Maven:

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.Michdo93</groupId>
        <artifactId>java-openhab-rest-client</artifactId>
        <version>2.0.0</version>
    </dependency>
</dependencies>
```

Gradle (Kotlin DSL):

```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}
dependencies {
    implementation("com.github.Michdo93:java-openhab-rest-client:2.0.0")
}
```

Without a build tool, put the JAR from the [releases](https://github.com/Michdo93/java-openhab-rest-client/releases)
on the class path: `java -cp java-openhab-rest-client-2.0.0.jar Main.java`.

## Quick start

```java
import io.github.michdo93.openhab.*;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", null, null,
                System.getenv("OPENHAB_TOKEN"));
        Items items = new Items(client);

        Object answer = items.getItem("Wohnzimmer_Licht");
        if (Json.isError(answer)) {
            System.out.println("Error: " + Json.error(answer));
            return;
        }
        Map<String, Object> item = Json.map(answer);
        System.out.println(item.get("label") + ": " + item.get("state"));

        items.sendCommand("Wohnzimmer_Licht", "ON");

        for (Map<String, Object> light : Json.list(items.getItems(Map.of("tags", "Light")))) {
            System.out.println(light.get("name"));
        }
    }
}
```

### Connecting

```java
new OpenHABClient(url, null, null, token);           // API token (recommended)
new OpenHABClient(url, username, password);          // Basic Authentication
new OpenHABClient(url, null, null, token, 30);       // timeout in seconds (default 10)
client.isLoggedIn                                     // true if openHAB answered
```

Never hard-code tokens – read them from an environment variable or a configuration file.

### Results

Every REST method returns what the Python library returns:

| Response | Java type |
|---|---|
| JSON object / array | `Map<String, Object>` / `List<Object>` (numbers as `Long`/`Double`) |
| text (e.g. `getItemState`) | `String` |
| empty body | `{"message": "OK"}` or `StatusResponse` (`status()`, optional `location`) |
| error | `{"error": "Item not found."}` – check with `Json.isError(result)` |

`Json` helps with the casts: `Json.map(r)`, `Json.list(r)` (array of objects), `Json.array(r)`,
`Json.get(r, "statusInfo", "status")`, `Json.str(...)`, `Json.isError(r)`, `Json.error(r)`,
`Json.parse(text)`, `Json.stringify(value)`. `Json.map` and `Json.list` throw an
`IllegalStateException` with the error text if the result is an error object.

### Optional parameters

Java has no keyword arguments. Every method therefore exists

- with **all** parameters (pass `null` for the default value),
- with the trailing optional parameters left out,
- and – if there are two or more optional parameters – with a `Map` of options:

```java
items.getItems();                                                  // all items
items.getItems("Switch");                                          // type
items.getItems(Map.of("tags", "Light", "fields", "name,state"));   // by name
persistence.getItemPersistenceData("Temperatur", "rrd4j",
        Map.of("startTime", "2026-11-01T00:00:00.000Z"));
```

Unknown option names are rejected with an `IllegalArgumentException`.

### Events (Server-Sent Events)

```java
try (SSEConnection stream = new ItemEvents(client).ItemStateChangedEvent("Wohnzimmer_*")) {
    if (stream.isError()) {
        System.out.println(Json.error(stream.error()));
        return;
    }
    for (Map<String, Object> event : stream.events()) {          // blocks, payload already decoded
        String name = event.get("topic").toString().split("/")[2];
        System.out.println(name + " -> " + Json.get(event, "payload", "value"));
    }
}
```

- `stream.events()` – events with decoded payload (ALIVE messages skipped), `events(true)` with them
- `stream.lines()` – raw lines (e.g. the connection id of `Events.initiateStateTracker()`)
- `stream.close()` – ends the stream; also from another thread, a blocked loop then returns
- there is no read timeout – a stream may stay quiet for hours
- `SSE.iterSSELines`, `SSE.iterSSEEvents`, `SSE.parseSSEData` – the names of the Python helpers

### Asynchronous calls

Each class has an `Async` variant whose methods return a `CompletableFuture`:

```java
AsyncItems items = new AsyncItems(client);
CompletableFuture<Object> a = items.getItemState("Wohnzimmer_Temperatur");
CompletableFuture<Object> b = items.getItemState("Werkstatt_Temperatur");
System.out.println(a.join() + " / " + b.join());
```

With Java 21 you can just as well call the synchronous methods from virtual threads.

### Low-level access

`client.get(path, headers, params)`, `client.post(path, headers, data, params)`, `client.put(...)`,
`client.delete(...)` and `client.executeSSE(path, headers, params)` reach any endpoint. They throw
`OpenHABHTTPError` (with `status` and `openhabMessage`) for 4xx/5xx and `OpenHABRequestException`
if no answer arrives. `data` may be a `String` (sent as text or JSON), a `Map`/`List` (sent as JSON)
or a number.

## Classes and methods

Parameters in brackets are optional. "options" means there is also a variant with a `Map` of
options. The Javadoc of every method (generated from the Python docstrings) describes the
parameters in detail.

### Actions

| Method | Parameters | Returns |
|---|---|---|
| `getActions` | thingUID, [language] | result |
| `executeAction` | thingUID, actionUID, actionInputs, [language] | result |

### Addons

| Method | Parameters | Returns |
|---|---|---|
| `getAddons` | [serviceID, language] · options | result |
| `getAddon` | addonID, [serviceID, language] · options | result |
| `getAddonConfig` | addonID, [serviceID] | result |
| `updateAddonConfig` | addonID, configData, [serviceID] | result |
| `installAddon` | addonID, [serviceID] | result |
| `uninstallAddon` | addonID, [serviceID] | result |
| `getAddonServices` | [language] | result |
| `getAddonSuggestions` | [language] | result |
| `getAddonTypes` | [serviceID, language] · options | result |
| `installAddonFromUrl` | url | result |

### Audio

| Method | Parameters | Returns |
|---|---|---|
| `getDefaultSink` | [language] | result |
| `getDefaultSource` | [language] | result |
| `getSinks` | [language] | result |
| `getSources` | [language] | result |

### Auth

| Method | Parameters | Returns |
|---|---|---|
| `getAPITokens` |  | result |
| `revokeAPIToken` | tokenName | result |
| `logout` | refreshToken, sessionID | result |
| `getSessions` |  | result |
| `getToken` | [useCookie, grantType, code, redirectURI, clientID, refreshToken, codeVerifier] · options | result |

### ChannelEvents

| Method | Parameters | Returns |
|---|---|---|
| `ChannelDescriptionChangedEvent` | [channelUID] | `SSEConnection` |
| `ChannelTriggeredEvent` | [channelUID] | `SSEConnection` |

### ChannelTypes

| Method | Parameters | Returns |
|---|---|---|
| `getChannelTypes` | [prefixes, language] · options | result |
| `getChannelType` | channelTypeUID, [language] | result |
| `getLinkableItemTypes` | channelTypeUID | result |

### ConfigDescriptions

| Method | Parameters | Returns |
|---|---|---|
| `getConfigDescriptions` | [scheme, language] · options | result |
| `getConfigDescription` | uri, [language] | result |

### Discovery

| Method | Parameters | Returns |
|---|---|---|
| `getDiscoveryBindings` |  | result |
| `getBindingInfo` | bindingID, [language] | result |
| `startBindingScan` | bindingID, [input] | result |

### Events

| Method | Parameters | Returns |
|---|---|---|
| `getEvents` | [topics] | `SSEConnection` |
| `initiateStateTracker` |  | `SSEConnection` |
| `updateSSEConnectionItems` | connectionID, items | result |

### Iconsets

| Method | Parameters | Returns |
|---|---|---|
| `getIconsets` | [language] | result |

### Inbox

| Method | Parameters | Returns |
|---|---|---|
| `getDiscoveredThings` | [includeIgnored] | result |
| `removeDiscoveryResult` | thingUID | result |
| `approveDiscoveryResult` | thingUID, thingLabel, [newThingID, language] · options | result |
| `ignoreDiscoveryResult` | thingUID | result |
| `unignoreDiscoveryResult` | thingUID | result |

### InboxEvents

| Method | Parameters | Returns |
|---|---|---|
| `InboxAddedEvent` | [thingUID] | `SSEConnection` |
| `InboxRemovedEvent` | [thingUID] | `SSEConnection` |
| `InboxUpdatedEvent` | [thingUID] | `SSEConnection` |

### ItemEvents

| Method | Parameters | Returns |
|---|---|---|
| `ItemEvent` |  | `SSEConnection` |
| `ItemAddedEvent` | [itemName] | `SSEConnection` |
| `ItemRemovedEvent` | [itemName] | `SSEConnection` |
| `ItemUpdatedEvent` | [itemName] | `SSEConnection` |
| `ItemCommandEvent` | [itemName] | `SSEConnection` |
| `ItemStateEvent` | [itemName] | `SSEConnection` |
| `ItemStatePredictedEvent` | [itemName] | `SSEConnection` |
| `ItemStateChangedEvent` | [itemName] | `SSEConnection` |
| `GroupItemStateChangedEvent` | [itemName, memberName] · options | `SSEConnection` |

### Items

| Method | Parameters | Returns |
|---|---|---|
| `getItems` | [type, tags, metadata, recursive, fields, staticDataOnly, language, parents] · options | result |
| `addOrUpdateItems` | items | result |
| `getItem` | itemName, [metadata, recursive, language, parents] · options | result |
| `addOrUpdateItem` | itemName, itemData, [language] | result |
| `sendCommand` | itemName, command, [source] | result |
| `postUpdate` | itemName, state, [source] | result |
| `deleteItem` | itemName | result |
| `addGroupMember` | itemName, memberItemName | result |
| `removeGroupMember` | itemName, memberItemName | result |
| `addMetadata` | itemName, namespace, metadata | result |
| `removeMetadata` | itemName, namespace | result |
| `getMetadataNamespaces` | itemName, [language] | result |
| `getSemanticItem` | itemName, semanticClass, [language] | result |
| `getItemState` | itemName | result |
| `updateItemState` | itemName, state, [language, source] · options | result |
| `addTag` | itemName, tag | result |
| `removeTag` | itemName, tag | result |
| `purgeOrphanedMetadata` |  | result |

### LinkEvents

| Method | Parameters | Returns |
|---|---|---|
| `ItemChannelLinkAddedEvent` | [itemName, channelUID] · options | `SSEConnection` |
| `ItemChannelLinkRemovedEvent` | [itemName, channelUID] · options | `SSEConnection` |

### Links

| Method | Parameters | Returns |
|---|---|---|
| `getLinks` | [channelUID, itemName] · options | result |
| `getLink` | itemName, channelUID | result |
| `linkItemToChannel` | itemName, channelUID, configuration | result |
| `unlinkItemFromChannel` | itemName, channelUID | result |
| `deleteAllLinks` | object | result |
| `getOrphanLinks` |  | result |
| `purgeUnusedLinks` |  | result |

### Logging

| Method | Parameters | Returns |
|---|---|---|
| `getLoggers` |  | result |
| `getLogger` | loggerName | result |
| `modifyOrAddLogger` | loggerName, level | result |
| `removeLogger` | loggerName | result |

### ModuleTypes

| Method | Parameters | Returns |
|---|---|---|
| `getModuleTypes` | [tags, typeFilter, language] | result |
| `getModuleType` | moduleTypeUID, [language] | result |

### Persistence

| Method | Parameters | Returns |
|---|---|---|
| `getServices` | [language] | result |
| `getServiceConfiguration` | serviceID | result |
| `setServiceConfiguration` | serviceID, config | result |
| `deleteServiceConfiguration` | serviceID | result |
| `getItemsFromService` | [serviceID, itemName] · options | result |
| `getItemPersistenceData` | itemName, [serviceID, startTime, endTime, page, pageLength, boundary, itemState, displayState, language] · options | result |
| `storeItemData` | itemName, time, state, [serviceID] | result |
| `deleteItemData` | itemName, startTime, endTime, serviceID | result |

### ProfileTypes

| Method | Parameters | Returns |
|---|---|---|
| `getProfileTypes` | [channelTypeUID, itemType, language] · options | result |

### Rules

| Method | Parameters | Returns |
|---|---|---|
| `getRules` | [prefix, tags, summary, staticDataOnly] · options | result |
| `createRule` | ruleData | result |
| `getRule` | ruleUID | result |
| `updateRule` | ruleUID, ruleData | result |
| `deleteRule` | ruleUID | result |
| `getModule` | ruleUID, moduleCategory, moduleID | result |
| `getModuleConfig` | ruleUID, moduleCategory, moduleID | result |
| `getModuleConfigParam` | ruleUID, moduleCategory, moduleID, param | result |
| `setModuleConfigParam` | ruleUID, moduleCategory, moduleID, param, value | result |
| `getActions` | ruleUID | result |
| `getConditions` | ruleUID | result |
| `getConfiguration` | ruleUID | result |
| `updateConfiguration` | ruleUID, configData | result |
| `setRuleState` | ruleUID, enable | result |
| `enable` | ruleUID | result |
| `disable` | ruleUID | result |
| `runNow` | ruleUID, [contextData] | result |
| `getTriggers` | ruleUID | result |
| `simulateSchedule` | fromTime, untilTime | result |

### Services

| Method | Parameters | Returns |
|---|---|---|
| `getServices` | [language] | result |
| `getService` | serviceID, [language] | result |
| `getServiceConfig` | serviceID | result |
| `updateServiceConfig` | serviceID, configData, [language] | result |
| `deleteServiceConfig` | serviceID | result |
| `getServiceContexts` | serviceID, [language] | result |

### Sitemaps

| Method | Parameters | Returns |
|---|---|---|
| `getSitemaps` |  | result |
| `getSitemap` | sitemapName, [type, jsonCallback, includeHidden, language] · options | result |
| `getSitemapPage` | sitemapName, pageID, [subscriptionID, includeHidden, language] · options | result |
| `getFullSitemap` | sitemapName, [subscriptionID, includeHidden, language] · options | result |
| `getSitemapEvents` | subscriptionID, [sitemapName, pageID] · options | `SSEConnection` |
| `getFullSitemapEvents` | subscriptionID, [sitemapName] | `SSEConnection` |
| `subscribeToSitemapEvents` |  | result |

### Systeminfo

| Method | Parameters | Returns |
|---|---|---|
| `getSystemInfo` |  | result |
| `getUoMInfo` |  | result |

### Tags

| Method | Parameters | Returns |
|---|---|---|
| `getTags` | [language] | result |
| `createTag` | tagData, [language] | result |
| `getTag` | tagID, [language] | result |
| `updateTag` | tagID, tagData, [language] | result |
| `deleteTag` | tagID, [language] | result |

### Templates

| Method | Parameters | Returns |
|---|---|---|
| `getTemplates` | [language] | result |
| `getTemplate` | templateUID, [language] | result |

### ThingEvents

| Method | Parameters | Returns |
|---|---|---|
| `ThingAddedEvent` | [thingUID] | `SSEConnection` |
| `ThingRemovedEvent` | [thingUID] | `SSEConnection` |
| `ThingUpdatedEvent` | [thingUID] | `SSEConnection` |
| `ThingStatusInfoEvent` | [thingUID] | `SSEConnection` |
| `ThingStatusInfoChangedEvent` | [thingUID] | `SSEConnection` |

### ThingTypes

| Method | Parameters | Returns |
|---|---|---|
| `getThingTypes` | [bindingID, language] · options | result |
| `getThingType` | thingTypeUID, [language] | result |

### Things

| Method | Parameters | Returns |
|---|---|---|
| `getThings` | [summary, staticDataOnly, language] · options | result |
| `createThing` | thingData, [language] | result |
| `getThing` | thingUID, [language] | result |
| `updateThing` | thingUID, thingData, [language] | result |
| `deleteThing` | thingUID, [force, language] · options | result |
| `updateThingConfiguration` | thingUID, configurationData, [language] | result |
| `getThingConfigStatus` | thingUID, [language] | result |
| `setThingStatus` | thingUID, enabled, [language] | result |
| `enableThing` | thingUID | result |
| `disableThing` | thingUID | result |
| `updateThingFirmware` | thingUID, firmwareVersion, [language] | result |
| `getThingFirmwareStatus` | thingUID, [language] | result |
| `getThingFirmwares` | thingUID, [language] | result |
| `getThingStatus` | thingUID, [language] | result |

### Transformations

| Method | Parameters | Returns |
|---|---|---|
| `getTransformations` |  | result |
| `getTransformation` | transformationUID | result |
| `updateTransformation` | transformationUID, transformationData | result |
| `deleteTransformation` | transformationUID | result |
| `getTransformationServices` |  | result |

### UI

| Method | Parameters | Returns |
|---|---|---|
| `getUIComponents` | namespace, [summary] | result |
| `addUIComponent` | namespace, componentData | result |
| `getUIComponent` | namespace, componentUID | result |
| `updateUIComponent` | namespace, componentUID, componentData | result |
| `deleteUIComponent` | namespace, componentUID | result |
| `getUITiles` |  | result |

### UUID

| Method | Parameters | Returns |
|---|---|---|
| `getUUID` |  | result |

### Voice

| Method | Parameters | Returns |
|---|---|---|
| `getDefaultVoice` | [language] | result |
| `startDialog` | sourceID, [ksID, sttID, ttsID, voiceID, hliIDs, sinkID, keyword, listeningItem, language] · options | result |
| `stopDialog` | sourceID | result |
| `getInterpreters` | [language] | result |
| `interpretText` | text, [language] | result |
| `getInterpreter` | interpreterID, [language] | result |
| `interpretTextBatch` | text, IDs, [language] | result |
| `listenAndAnswer` | sourceID, sttID, ttsID, voiceID, hliIDs, sinkID, listeningItem, [language] | result |
| `sayText` | text, voiceID, sinkID, [volume] | result |
| `getVoices` | [language] | result |

Every class `X` also exists as `AsyncX` with `CompletableFuture` results.

## Changes in 2.0.0

2.0.0 is generated from the Python reference and replaces the hand-written 1.x:

- results are decoded JSON (`Map`/`List`) instead of raw JSON strings
- errors are returned as `{"error": "..."}` instead of throwing `OpenHABException`
- 42 methods that were missing in 1.x (e.g. `Links.linkItemToChannel`, `Inbox.approveDiscoveryResult`,
  `UI.*`, `Voice.interpretText`, `Sitemaps.subscribeToSitemapEvents`) and the classes `ThingEvents`,
  `InboxEvents`, `LinkEvents`, `ChannelEvents`
- fixes: `Persistence.storeItemData` sends the state as query parameter, `ItemEvents.ItemEvent()`
  uses `openhab/items/*`, `#` in UIDs is encoded, event streams have no read timeout
- `SSEConnection` instead of callbacks; `Async…` classes with `CompletableFuture`

## Development

```bash
# regenerate the REST classes from python-openhab-rest-client
python3 tools/py2java.py ../python-openhab-rest-client/openhab src/main/java/io/github/michdo93/openhab
mvn package                        # unit tests run against a local HTTP server
OPENHAB_URL=http://127.0.0.1:8080 OPENHAB_TOKEN=oh.… mvn test   # plus integration tests
```

Hand-written: `OpenHABClient`, `Json`, `SSEConnection`, `SSE`, `StatusResponse`, the exceptions and
`Py` (runtime helpers of the generated code). Everything else comes from `tools/py2java.py`.

## License

MIT – see [LICENSE](LICENSE).
