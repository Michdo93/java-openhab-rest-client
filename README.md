# java-openhab-rest-client

A Java client for the openHAB REST API. This library enables easy interaction with the openHAB REST API to control smart home devices, retrieve status information, and process events — from any Java application, server, or tool.

It mirrors the [python-openhab-rest-client](https://github.com/Michdo93/python-openhab-rest-client) library: same class names, same method names, same usage pattern.

**Zero external dependencies** — built entirely on `java.net.HttpURLConnection`, which is part of the Java standard library. No third-party HTTP client needed.

## Features

Supports the following openHAB REST API endpoints:

- Actions
- Addons
- Audio
- Auth
- ChannelTypes
- ConfigDescriptions
- Discovery
- Events (general + ItemEvents)
- Iconsets
- Inbox
- Items
- Links
- Logging
- ModuleTypes
- Persistence
- ProfileTypes
- Rules
- Services
- Sitemaps
- Systeminfo
- Tags
- Templates
- ThingTypes
- Things
- Transformations
- UI
- UUID
- Voice

Server-Sent Events (SSE) are supported via the `SSEConnection` class, which implements `Iterable<String>` and works with try-with-resources.

## Requirements

- **Java 11 or higher**
- No external dependencies

---

## Adding the Library to Your Project

There are four ways to add `java-openhab-rest-client` to your project.

---

### Option 1: JitPack (Maven)

JitPack builds and serves the library directly from GitHub. This is the simplest approach for Maven projects.

Add the JitPack repository and the dependency to your `pom.xml`:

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
        <version>1.0.1</version>
    </dependency>
</dependencies>
```

For Gradle (Groovy DSL):

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.Michdo93:java-openhab-rest-client:1.0.1'
}
```

For Gradle (Kotlin DSL):

```kotlin
repositories {
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.Michdo93:java-openhab-rest-client:1.0.1")
}
```

---

### Option 2: GitHub Packages (Maven)

The library is also published to GitHub Packages. GitHub Packages requires authentication — you need a GitHub account and a Personal Access Token (PAT) with at least `read:packages` scope.

Add the following to your `~/.m2/settings.xml`:

```xml
<settings>
    <servers>
        <server>
            <id>github</id>
            <username>YOUR_GITHUB_USERNAME</username>
            <password>YOUR_GITHUB_TOKEN</password>
        </server>
    </servers>
</settings>
```

Then add the repository and dependency to your `pom.xml`:

```xml
<repositories>
    <repository>
        <id>github</id>
        <url>https://maven.pkg.github.com/Michdo93/java-openhab-rest-client</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>io.github.michdo93</groupId>
        <artifactId>java-openhab-rest-client</artifactId>
        <version>1.0.1</version>
    </dependency>
</dependencies>
```

---

### Option 3: Download the JAR and add it manually

Download the pre-built JAR from the [GitHub Releases page](https://github.com/Michdo93/java-openhab-rest-client/releases) and add it to your project manually.

#### Maven (system scope)

Place the JAR in your project, e.g. `libs/java-openhab-rest-client-1.0.1.jar`, then add:

```xml
<dependency>
    <groupId>io.github.michdo93</groupId>
    <artifactId>java-openhab-rest-client</artifactId>
    <version>1.0.1</version>
    <scope>system</scope>
    <systemPath>${project.basedir}/libs/java-openhab-rest-client-1.0.1.jar</systemPath>
</dependency>
```

#### Gradle (Groovy DSL)

```groovy
dependencies {
    implementation fileTree(dir: 'libs', include: ['*.jar'])
}
```

#### Gradle (Kotlin DSL)

```kotlin
dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
}
```

#### Plain Java (classpath)

Compile and run with the JAR on the classpath:

```bash
javac -cp java-openhab-rest-client-1.0.1.jar MyApp.java
java -cp .:java-openhab-rest-client-1.0.1.jar MyApp
```

On Windows:

```cmd
javac -cp java-openhab-rest-client-1.0.1.jar MyApp.java
java -cp .;java-openhab-rest-client-1.0.1.jar MyApp
```

#### IntelliJ IDEA

1. Copy the JAR to your project (e.g. `libs/`).
2. Open **File → Project Structure → Modules → Dependencies**.
3. Click **+** → **JARs or directories** and select the JAR.
4. Click **Apply** and **OK**.

#### Eclipse

1. Copy the JAR to your project (e.g. `libs/`).
2. Right-click the project → **Build Path → Add External Archives**.
3. Select the JAR and confirm.

---

### Option 4: Build from source

Clone the repository and build with Maven:

```bash
git clone https://github.com/Michdo93/java-openhab-rest-client.git
cd java-openhab-rest-client
mvn package -DskipTests
```

The built JAR is placed in `target/java-openhab-rest-client-1.0.1.jar`. Add it to your project as described in Option 3.

---

## Import

All classes are in the package `io.github.michdo93.openhab`. Import what you need:

```java
import io.github.michdo93.openhab.OpenHABClient;
import io.github.michdo93.openhab.OpenHABException;
import io.github.michdo93.openhab.Items;
import io.github.michdo93.openhab.Things;
import io.github.michdo93.openhab.Rules;
import io.github.michdo93.openhab.ItemEvents;
import io.github.michdo93.openhab.SSEConnection;
// ... and so on for each class you use
```

Or import all at once with a wildcard (not recommended for production, but convenient for testing):

```java
import io.github.michdo93.openhab.*;
```

---

## Usage

### Authentication

#### Basic Authentication

```java
OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "openhab", "habopen");
```

#### Token-based Authentication

```java
OpenHABClient client = new OpenHABClient(
    "http://127.0.0.1:8080",
    "oh.openhab.U0doM1Lz4kJ6tPlVGjH17jjm4ZcTHIHi7sMwESzrIybKbCGySmBMtysPnObQLuLf7PgqnI7jWQ5LosySY8Q"
);
```

#### myopenhab.org Cloud

```java
OpenHABClient client = new OpenHABClient("https://myopenhab.org", "your@email.com", "yourpassword");
```

The constructor automatically calls `login()` to verify connectivity. Check `client.isLoggedIn()` afterwards:

```java
if (!client.isLoggedIn()) {
    System.err.println("Connection failed.");
    System.exit(1);
}
```

### REST Requests

All API methods throw `OpenHABException` on HTTP errors or connection failures. Return values are `Object` — the actual type at runtime is either a raw JSON `String`, a plain-text `String`, or a `Map<String,String>` containing `{"status":"NNN"}` for empty responses.

Parse the JSON with any library you prefer (Gson, Jackson, org.json, etc.):

```java
import io.github.michdo93.openhab.OpenHABClient;
import io.github.michdo93.openhab.OpenHABException;
import io.github.michdo93.openhab.Items;

public class Main {
    public static void main(String[] args) {
        try {
            OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "openhab", "habopen");
            Items itemsAPI = new Items(client);

            Object result = itemsAPI.getItems();
            System.out.println(result); // raw JSON string

            itemsAPI.sendCommand("MyLightSwitch", "ON");
        } catch (OpenHABException e) {
            System.err.println("Error " + e.getStatusCode() + ": " + e.getMessage());
        }
    }
}
```

### Server-Sent Events (SSE)

SSE streams are returned as `SSEConnection` objects. `SSEConnection` implements `Iterable<String>` and `Closeable`:

```java
import io.github.michdo93.openhab.OpenHABClient;
import io.github.michdo93.openhab.OpenHABException;
import io.github.michdo93.openhab.ItemEvents;
import io.github.michdo93.openhab.SSEConnection;

OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "openhab", "habopen");
ItemEvents itemEvents = new ItemEvents(client);

// try-with-resources closes the stream automatically
try (SSEConnection sse = itemEvents.ItemStateChangedEvent("MyLightSwitch")) {
    for (String data : sse) {
        // data is the raw JSON payload after "data: "
        System.out.println(data);
        // Parse with Gson/Jackson/org.json as needed
    }
} catch (OpenHABException e) {
    System.err.println("SSE error: " + e.getMessage());
}
```

Or use `nextEvent()` to control the loop manually:

```java
try (SSEConnection sse = itemEvents.ItemStateChangedEvent()) {
    String payload;
    while ((payload = sse.nextEvent()) != null) {
        System.out.println("Event: " + payload);
    }
} catch (OpenHABException e) {
    System.err.println("SSE error: " + e.getMessage());
}
```

### Parsing Responses

All REST methods return `Object`. Cast to `String` for JSON/text responses:

```java
Object result = itemsAPI.getItem("MyLightSwitch");
if (result instanceof String json) {
    // parse json with Gson, Jackson, or org.json
}
```

### Running the Test Application

After building with Maven, run the bundled test application:

```bash
mvn package -DskipTests
java -jar target/java-openhab-rest-client-1.0.1.jar
```

Edit the connection settings at the top of `OpenHABClientTest.java` before building.

---

## Full List of Methods

All methods throw `OpenHABException` unless otherwise noted.

---

### OpenHABClient

The core HTTP client. All API classes receive an `OpenHABClient` instance.

#### Package

```java
import io.github.michdo93.openhab.OpenHABClient;
```

#### Constructors

```java
// Basic Authentication
OpenHABClient(String url, String username, String password)

// Token Authentication
OpenHABClient(String url, String token)

// Full constructor
OpenHABClient(String url, String username, String password, String token)
```

**Parameters:**
- `url` — Base URL of the openHAB server (e.g. `"http://127.0.0.1:8080"`). Trailing slash is stripped automatically.
- `username` — Username for Basic Authentication, or `null`.
- `password` — Password for Basic Authentication, or `null`.
- `token` — Bearer token for Token Authentication, or `null`.

The constructor automatically calls `login()`.

**Example:**

```java
// Basic Auth
OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "openhab", "habopen");

// Token Auth
OpenHABClient client = new OpenHABClient("http://127.0.0.1:8080", "oh.openhab.xxxx");

// Cloud
OpenHABClient client = new OpenHABClient("https://myopenhab.org", "user@example.com", "pass");
```

#### Methods

##### `login()`

Verifies connectivity. Called automatically by the constructor. Sets `isLoggedIn()` and `isCloud()`.

```java
client.login();
System.out.println(client.isLoggedIn()); // true
```

##### `isLoggedIn()`

Returns `true` if the last `login()` succeeded.

**Returns:** `boolean`

##### `isCloud()`

Returns `true` when connected to `myopenhab.org`.

**Returns:** `boolean`

##### `getBaseUrl()`

Returns the base URL (without trailing slash).

**Returns:** `String`

##### `get(String endpoint, Map<String,String> headers, Map<String,String> params)`

Sends a GET request.

**Returns:** `Object` — JSON `String`, plain-text `String`, or `Map<String,String>` for empty responses.

##### `post(String endpoint, Map<String,String> headers, String body, Map<String,String> params)`

Sends a POST request.

**Returns:** `Object`

##### `put(String endpoint, Map<String,String> headers, String body, Map<String,String> params)`

Sends a PUT request.

**Returns:** `Object`

##### `delete(String endpoint, Map<String,String> headers, String body, Map<String,String> params)`

Sends a DELETE request.

**Returns:** `Object`

##### Convenience overloads

```java
client.get(String endpoint)
client.get(String endpoint, Map<String,String> params)
client.post(String endpoint, String body)
client.put(String endpoint, String body)
client.delete(String endpoint)
```

##### Static helper methods

```java
// Build a header map: OpenHABClient.headers("Content-Type", "application/json", "Accept", "*/*")
public static Map<String,String> headers(String... kv)

// Build a params map (null values are filtered): OpenHABClient.params("type", "Switch", "tags", null)
public static Map<String,String> params(String... kv)
```

---

### OpenHABException

Thrown by all REST methods on HTTP errors or connection failures.

#### Package

```java
import io.github.michdo93.openhab.OpenHABException;
```

#### Methods

##### `getStatusCode()`

Returns the HTTP status code, or `-1` if not applicable (e.g. connection error).

**Returns:** `int`

**Example:**

```java
try {
    itemsAPI.sendCommand("NonExistentItem", "ON");
} catch (OpenHABException e) {
    System.err.println("HTTP " + e.getStatusCode() + ": " + e.getMessage());
}
```

---

### SSEConnection

Wraps an active SSE HTTP connection. Implements `Iterable<String>` and `Closeable`.

#### Package

```java
import io.github.michdo93.openhab.SSEConnection;
```

#### Methods

##### `nextEvent()`

Blocks until the next `data:` event arrives. Returns the raw payload (everything after `"data: "`), or `null` if the stream ends.

**Returns:** `String` or `null`

##### `hasNextEvent()`

Returns `true` if the connection is still open.

**Returns:** `boolean`

##### `close()`

Closes the SSE stream and underlying HTTP connection. Called automatically by try-with-resources.

##### `iterator()`

Returns an `Iterator<String>` for use in for-each loops. Each element is a raw data payload.

**Example:**

```java
try (SSEConnection sse = itemEvents.ItemStateChangedEvent("testSwitch")) {
    for (String data : sse) {
        System.out.println(data);
    }
}
```

---

### Actions

Provides methods to retrieve and execute thing actions.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Actions;

Actions actions = new Actions(client);
```

#### Methods

##### `getActions()`

Gets all available actions for all things.

**Returns:** `Object`

##### `getActions(String thingUID)`

Gets all available actions for a specific thing.

**Parameters:**
- `thingUID` — The UID of the thing.

**Returns:** `Object`

##### `executeAction(String thingUID, String actionUid, String inputJson)`

Executes an action on a thing.

**Parameters:**
- `thingUID` — The UID of the thing.
- `actionUid` — The UID of the action.
- `inputJson` — JSON string with input parameters.

**Returns:** `Object`

**Example:**

```java
actions.executeAction(
    "myThingUID",
    "myActionUID",
    "{\"param1\":\"value1\"}"
);
```

---

### Addons

Provides methods to manage openHAB add-ons.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Addons;

Addons addons = new Addons(client);
```

#### Methods

##### `getAddons()`

Gets all available add-ons.

**Returns:** `Object`

##### `getAddons(String serviceId, String language)`

Gets all add-ons filtered by service ID and language.

**Parameters:**
- `serviceId` — Filter by service ID (may be `null`).
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `getAddon(String addonId)`

Gets a specific add-on by ID.

**Parameters:**
- `addonId` — The add-on identifier.

**Returns:** `Object`

##### `getAddon(String addonId, String serviceId, String language)`

Gets a specific add-on with service and language filter.

**Returns:** `Object`

##### `installAddon(String addonId)`

Installs an add-on.

**Parameters:**
- `addonId` — The add-on identifier.

**Returns:** `Object`

##### `installAddon(String addonId, String serviceId)`

Installs an add-on via a specific service.

**Returns:** `Object`

##### `uninstallAddon(String addonId)`

Uninstalls an add-on.

**Parameters:**
- `addonId` — The add-on identifier.

**Returns:** `Object`

##### `uninstallAddon(String addonId, String serviceId)`

Uninstalls an add-on via a specific service.

**Returns:** `Object`

##### `getAddonTypes()`

Gets all available add-on types.

**Returns:** `Object`

##### `getAddonTypes(String language)`

Gets all add-on types with language filter.

**Returns:** `Object`

##### `getAddonSuggestions()`

Gets suggested add-ons for installation.

**Returns:** `Object`

##### `getAddonSuggestions(String language)`

Gets add-on suggestions with language filter.

**Returns:** `Object`

##### `getAddonServices()`

Gets all available add-on services.

**Returns:** `Object`

##### `getAddonServices(String language)`

Gets add-on services with language filter.

**Returns:** `Object`

---

### Audio

Provides methods to interact with the openHAB audio system.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Audio;

Audio audio = new Audio(client);
```

#### Methods

##### `getDefaultSink()`

Gets the default audio sink.

**Returns:** `Object`

##### `getDefaultSource()`

Gets the default audio source.

**Returns:** `Object`

##### `getSinks()`

Gets all available audio sinks.

**Returns:** `Object`

##### `getSources()`

Gets all available audio sources.

**Returns:** `Object`

---

### Auth

Provides methods for authentication token and session management.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Auth;

Auth auth = new Auth(client);
```

#### Methods

##### `getAPITokens()`

Gets all API tokens for the current user.

**Returns:** `Object`

##### `createAPIToken(String tokenName, String scope)`

Creates a new API token.

**Parameters:**
- `tokenName` — The name for the new token.
- `scope` — The scope of the token.

**Returns:** `Object`

##### `deleteAPIToken(String tokenName)`

Deletes an API token.

**Parameters:**
- `tokenName` — The name of the token to delete.

**Returns:** `Object`

##### `getSessions()`

Gets all active sessions for the current user.

**Returns:** `Object`

##### `deleteSession(String sessionId)`

Deletes a specific session.

**Parameters:**
- `sessionId` — The session ID to delete.

**Returns:** `Object`

##### `getToken(String grantType, String username, String password, String refreshToken, String clientId, String redirectUri)`

Obtains access and refresh tokens via OAuth.

**Parameters:**
- `grantType` — The OAuth grant type.
- `username` — Username (for password grant).
- `password` — Password (for password grant).
- `refreshToken` — Refresh token (for refresh grant).
- `clientId` — OAuth client ID.
- `redirectUri` — OAuth redirect URI.

**Returns:** `Object`

##### `logout(String refreshToken, String id)`

Terminates a session.

**Parameters:**
- `refreshToken` — The refresh token.
- `id` — The session ID.

**Returns:** `Object`

---

### ChannelTypes

Provides methods to retrieve channel type information.

#### Package & Constructor

```java
import io.github.michdo93.openhab.ChannelTypes;

ChannelTypes channelTypes = new ChannelTypes(client);
```

#### Methods

##### `getChannelTypes()`

Gets all available channel types.

**Returns:** `Object`

##### `getChannelTypes(String bindingId, String language)`

Gets channel types filtered by binding ID and language.

**Parameters:**
- `bindingId` — Filter by binding ID (may be `null`).
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `getChannelType(String channelTypeUID)`

Gets a specific channel type.

**Parameters:**
- `channelTypeUID` — The UID of the channel type.

**Returns:** `Object`

##### `getChannelType(String channelTypeUID, String language)`

Gets a specific channel type with language filter.

**Returns:** `Object`

##### `getLinkableItemTypes(String channelTypeUID)`

Gets item types that can be linked to a trigger channel type.

**Parameters:**
- `channelTypeUID` — The UID of the channel type.

**Returns:** `Object`

---

### ConfigDescriptions

Provides methods to retrieve configuration descriptions.

#### Package & Constructor

```java
import io.github.michdo93.openhab.ConfigDescriptions;

ConfigDescriptions configDescriptions = new ConfigDescriptions(client);
```

#### Methods

##### `getConfigDescriptions()`

Gets all configuration descriptions.

**Returns:** `Object`

##### `getConfigDescriptions(String scheme, String language)`

Gets configuration descriptions filtered by scheme and language.

**Parameters:**
- `scheme` — Filter by scheme (may be `null`).
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `getConfigDescription(String uri)`

Gets a specific configuration description by URI.

**Parameters:**
- `uri` — The URI of the configuration description.

**Returns:** `Object`

##### `getConfigDescription(String uri, String language)`

Gets a specific configuration description with language filter.

**Returns:** `Object`

---

### Discovery

Provides methods to interact with the openHAB discovery service.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Discovery;

Discovery discovery = new Discovery(client);
```

#### Methods

##### `getDiscoveryBindings()`

Gets all bindings that support discovery.

**Returns:** `Object`

##### `scan(String bindingId)`

Starts the discovery scan for a binding.

**Parameters:**
- `bindingId` — The ID of the binding to scan.

**Returns:** `Object`

**Example:**

```java
discovery.scan("zwave");
```

---

### Events

Provides general openHAB event bus access via SSE.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Events;
import io.github.michdo93.openhab.SSEConnection;

Events events = new Events(client);
```

#### Methods

##### `getEvents()`

Gets a stream of all openHAB events.

**Returns:** `SSEConnection`

##### `getEvents(String topics)`

Gets events filtered by topic.

**Parameters:**
- `topics` — Comma-separated list of topics to filter.

**Returns:** `SSEConnection`

##### `initiateStateTracker()`

Initiates a new SSE state tracker connection.

**Returns:** `SSEConnection`

##### `updateSSEConnectionItems(String connectionID, String itemsJson)`

Updates the items tracked by an existing SSE state tracker connection.

**Parameters:**
- `connectionID` — The connection ID returned by `initiateStateTracker()`.
- `itemsJson` — JSON array of item names to track.

**Returns:** `Object`

**Example:**

```java
try (SSEConnection sse = events.getEvents("openhab/items/*/statechanged")) {
    for (String data : sse) {
        System.out.println(data);
    }
}
```

---

### ItemEvents

Provides SSE streams for item-related events. Each method returns an `SSEConnection`. Methods are overloaded: the no-argument form subscribes to all items (`"*"`), the single-argument form filters by item name.

#### Package & Constructor

```java
import io.github.michdo93.openhab.ItemEvents;
import io.github.michdo93.openhab.SSEConnection;

ItemEvents itemEvents = new ItemEvents(client);
```

#### Methods

##### `ItemEvent()`

Subscribes to all item events.

**Returns:** `SSEConnection`

##### `ItemAddedEvent()` / `ItemAddedEvent(String itemName)`

Subscribes to item added events, optionally filtered by item name.

**Parameters:**
- `itemName` (optional) — Item name to filter (default: all items).

**Returns:** `SSEConnection`

##### `ItemRemovedEvent()` / `ItemRemovedEvent(String itemName)`

Subscribes to item removed events.

**Returns:** `SSEConnection`

##### `ItemUpdatedEvent()` / `ItemUpdatedEvent(String itemName)`

Subscribes to item updated events.

**Returns:** `SSEConnection`

##### `ItemCommandEvent()` / `ItemCommandEvent(String itemName)`

Subscribes to item command events.

**Returns:** `SSEConnection`

##### `ItemStateEvent()` / `ItemStateEvent(String itemName)`

Subscribes to item state events.

**Returns:** `SSEConnection`

##### `ItemStatePredictedEvent()` / `ItemStatePredictedEvent(String itemName)`

Subscribes to item state predicted events.

**Returns:** `SSEConnection`

##### `ItemStateChangedEvent()` / `ItemStateChangedEvent(String itemName)`

Subscribes to item state changed events.

**Returns:** `SSEConnection`

```java
try (SSEConnection sse = itemEvents.ItemStateChangedEvent("MyLightSwitch")) {
    for (String data : sse) {
        // data = raw JSON payload, e.g. {"type":"ItemStateChangedEvent","topic":"...","payload":"..."}
        System.out.println(data);
    }
} catch (OpenHABException e) {
    System.err.println(e.getMessage());
}
```

##### `GroupItemStateChangedEvent(String itemName, String memberName)`

Subscribes to group item state changed events for a specific member.

**Parameters:**
- `itemName` — The group item name.
- `memberName` — The member item name.

**Returns:** `SSEConnection`

---

### Iconsets

Provides methods to retrieve available iconsets.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Iconsets;

Iconsets iconsets = new Iconsets(client);
```

#### Methods

##### `getIconsets()`

Gets all available iconsets.

**Returns:** `Object`

##### `getIconsets(String language)`

Gets iconsets with language filter.

**Parameters:**
- `language` — Language for the response.

**Returns:** `Object`

---

### Inbox

Provides methods to manage the openHAB inbox (discovery results).

#### Package & Constructor

```java
import io.github.michdo93.openhab.Inbox;

Inbox inbox = new Inbox(client);
```

#### Methods

##### `getDiscoveredThings()`

Gets all discovered things from the inbox.

**Returns:** `Object`

##### `approve(String thingUID, String thingLabel, String newThingId)`

Approves a discovery result and creates the thing.

**Parameters:**
- `thingUID` — The UID of the thing to approve.
- `thingLabel` — The label for the new thing.
- `newThingId` — Optional new thing ID (may be `null`).

**Returns:** `Object`

##### `delete(String thingUID)`

Removes a discovery result from the inbox.

**Parameters:**
- `thingUID` — The UID of the thing to remove.

**Returns:** `Object`

##### `ignore(String thingUID)`

Marks a discovery result as ignored.

**Parameters:**
- `thingUID` — The UID of the thing to ignore.

**Returns:** `Object`

##### `unignore(String thingUID)`

Removes the ignore flag from a discovery result.

**Parameters:**
- `thingUID` — The UID of the thing to unignore.

**Returns:** `Object`

---

### Items

Provides methods to manage openHAB items.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Items;

Items itemsAPI = new Items(client);
```

#### Methods

##### `getItems()`

Gets all available items.

**Returns:** `Object`

##### `getItems(String type, String tags, String metadata, boolean recursive, String fields, boolean staticDataOnly, String language)`

Gets items with filters.

**Parameters:**
- `type` — Item type filter (may be `null`).
- `tags` — Tag filter (may be `null`).
- `metadata` — Metadata selector (may be `null`, defaults to `".*"` server-side).
- `recursive` — Fetch group members recursively.
- `fields` — Comma-separated field names to return (may be `null`).
- `staticDataOnly` — Return only cached data.
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `addOrUpdateItems(String itemsJson)`

Adds or updates a list of items.

**Parameters:**
- `itemsJson` — JSON array of item data objects.

**Returns:** `Object`

##### `getItem(String itemName)`

Gets a single item.

**Parameters:**
- `itemName` — The item name.

**Returns:** `Object`

##### `getItem(String itemName, String metadata, boolean recursive, String language)`

Gets a single item with options.

**Parameters:**
- `itemName` — The item name.
- `metadata` — Metadata selector (may be `null`).
- `recursive` — Fetch group members recursively.
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `addOrUpdateItem(String itemName, String itemDataJson)`

Adds or updates a single item.

**Parameters:**
- `itemName` — The item name.
- `itemDataJson` — JSON object with item data.

**Returns:** `Object`

##### `addOrUpdateItem(String itemName, String itemDataJson, String language)`

Adds or updates a single item with language filter.

**Returns:** `Object`

##### `sendCommand(String itemName, String command)`

Sends a command to an item.

**Parameters:**
- `itemName` — The item name.
- `command` — The command to send (e.g. `"ON"`, `"OFF"`, `"50"`).

**Returns:** `Object`

```java
itemsAPI.sendCommand("MyLightSwitch", "ON");
```

##### `postUpdate(String itemName, String state)`

Updates the state of an item (alias for `updateItemState`).

**Parameters:**
- `itemName` — The item name.
- `state` — The new state.

**Returns:** `Object`

##### `deleteItem(String itemName)`

Removes an item from the registry.

**Parameters:**
- `itemName` — The item name.

**Returns:** `Object`

##### `addGroupMember(String itemName, String memberItemName)`

Adds a member to a group item.

**Parameters:**
- `itemName` — The group item name.
- `memberItemName` — The member item name.

**Returns:** `Object`

##### `removeGroupMember(String itemName, String memberItemName)`

Removes a member from a group item.

**Parameters:**
- `itemName` — The group item name.
- `memberItemName` — The member item name.

**Returns:** `Object`

##### `addMetadata(String itemName, String namespace, String metadataJson)`

Adds metadata to an item.

**Parameters:**
- `itemName` — The item name.
- `namespace` — The metadata namespace.
- `metadataJson` — JSON object with the metadata.

**Returns:** `Object`

##### `removeMetadata(String itemName, String namespace)`

Removes metadata from an item.

**Parameters:**
- `itemName` — The item name.
- `namespace` — The metadata namespace.

**Returns:** `Object`

##### `getMetadataNamespaces(String itemName)`

Gets all metadata namespaces of an item.

**Parameters:**
- `itemName` — The item name.

**Returns:** `Object`

##### `getMetadataNamespaces(String itemName, String language)`

Gets metadata namespaces with language filter.

**Returns:** `Object`

##### `getSemanticItem(String itemName, String semanticClass)`

Gets the item that defines the requested semantics.

**Parameters:**
- `itemName` — The item name.
- `semanticClass` — The requested semantic class.

**Returns:** `Object`

##### `getSemanticItem(String itemName, String semanticClass, String language)`

Gets the semantic item with language filter.

**Returns:** `Object`

##### `getItemState(String itemName)`

Gets the current state of an item as plain text.

**Parameters:**
- `itemName` — The item name.

**Returns:** `Object` — the state as a plain-text `String`.

```java
Object state = itemsAPI.getItemState("MyLightSwitch");
System.out.println(state); // "ON"
```

##### `updateItemState(String itemName, String state)`

Updates the state of an item.

**Parameters:**
- `itemName` — The item name.
- `state` — The new state.

**Returns:** `Object`

##### `updateItemState(String itemName, String state, String language)`

Updates the item state with language filter.

**Returns:** `Object`

##### `addTag(String itemName, String tag)`

Adds a tag to an item.

**Parameters:**
- `itemName` — The item name.
- `tag` — The tag to add.

**Returns:** `Object`

##### `removeTag(String itemName, String tag)`

Removes a tag from an item.

**Parameters:**
- `itemName` — The item name.
- `tag` — The tag to remove.

**Returns:** `Object`

##### `purgeOrphanedMetadata()`

Removes unused/orphaned metadata from all items.

**Returns:** `Object`

---

### Links

Provides methods to manage item-channel links.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Links;

Links links = new Links(client);
```

#### Methods

##### `getLinks()`

Gets all links.

**Returns:** `Object`

##### `getLinks(String itemName, String channelUID)`

Gets links filtered by item name and/or channel UID.

**Parameters:**
- `itemName` — Filter by item name (may be `null`).
- `channelUID` — Filter by channel UID (may be `null`).

**Returns:** `Object`

##### `getLink(String itemName, String channelUID)`

Gets a specific link.

**Parameters:**
- `itemName` — The item name.
- `channelUID` — The channel UID.

**Returns:** `Object`

##### `link(String itemName, String channelUID, String linkJson)`

Links an item to a channel with configuration.

**Parameters:**
- `itemName` — The item name.
- `channelUID` — The channel UID.
- `linkJson` — JSON object with link configuration.

**Returns:** `Object`

##### `link(String itemName, String channelUID)`

Links an item to a channel with default configuration.

**Parameters:**
- `itemName` — The item name.
- `channelUID` — The channel UID.

**Returns:** `Object`

##### `unlink(String itemName, String channelUID)`

Unlinks an item from a channel.

**Parameters:**
- `itemName` — The item name.
- `channelUID` — The channel UID.

**Returns:** `Object`

##### `getOrphanLinks()`

Gets all orphan links (links to non-existent channels).

**Returns:** `Object`

##### `purgeUnusedLinks()`

Removes all unused/orphaned links.

**Returns:** `Object`

---

### Logging

Provides methods to manage openHAB loggers.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Logging;

Logging logging = new Logging(client);
```

#### Methods

##### `getLoggers()`

Gets all loggers and their levels.

**Returns:** `Object`

##### `getLogger(String loggerName)`

Gets a specific logger.

**Parameters:**
- `loggerName` — The logger name.

**Returns:** `Object`

##### `modifyOrAddLogger(String loggerName, String level)`

Modifies or adds a logger.

**Parameters:**
- `loggerName` — The logger name.
- `level` — The log level (`"DEBUG"`, `"INFO"`, `"WARN"`, `"ERROR"`).

**Returns:** `Object`

##### `removeLogger(String loggerName)`

Removes a logger.

**Parameters:**
- `loggerName` — The logger name.

**Returns:** `Object`

---

### ModuleTypes

Provides methods to retrieve rule module types.

#### Package & Constructor

```java
import io.github.michdo93.openhab.ModuleTypes;

ModuleTypes moduleTypes = new ModuleTypes(client);
```

#### Methods

##### `getModuleTypes()`

Gets all module types.

**Returns:** `Object`

##### `getModuleTypes(String type, String language)`

Gets module types filtered by type and language.

**Parameters:**
- `type` — Filter by type (e.g. `"trigger"`, `"condition"`, `"action"`; may be `null`).
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `getModuleType(String moduleTypeUID)`

Gets a specific module type.

**Parameters:**
- `moduleTypeUID` — The UID of the module type.

**Returns:** `Object`

##### `getModuleType(String moduleTypeUID, String language)`

Gets a specific module type with language filter.

**Returns:** `Object`

---

### Persistence

Provides methods to interact with openHAB persistence services.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Persistence;

Persistence persistence = new Persistence(client);
```

#### Methods

##### `getServices()`

Gets all persistence services.

**Returns:** `Object`

##### `getItems()`

Gets all items available via the default persistence service.

**Returns:** `Object`

##### `getItems(String serviceId)`

Gets all items available via a specific persistence service.

**Parameters:**
- `serviceId` — The persistence service ID.

**Returns:** `Object`

##### `getItemPersistenceData(String itemName)`

Gets all persisted data for an item (default service, all time).

**Parameters:**
- `itemName` — The item name.

**Returns:** `Object`

##### `getItemPersistenceData(String itemName, String serviceId, String startTime, String endTime, Integer page, Integer pageLength, Boolean boundary)`

Gets item persistence data with full options.

**Parameters:**
- `itemName` — The item name.
- `serviceId` — The persistence service ID (may be `null`).
- `startTime` — Start timestamp (may be `null`).
- `endTime` — End timestamp (may be `null`).
- `page` — Page number (may be `null`, defaults to 1).
- `pageLength` — Items per page (may be `null`, defaults to 50).
- `boundary` — Include boundary values (may be `null`).

**Returns:** `Object`

```java
Object data = persistence.getItemPersistenceData(
    "MyTemperatureSensor",
    "rrd4j",
    "2024-01-01T00:00:00.000+0000",
    "2024-01-02T00:00:00.000+0000",
    1, 100, false
);
```

##### `storeItemData(String itemName, String time, String state, String serviceId)`

Stores a data point for an item.

**Parameters:**
- `itemName` — The item name.
- `time` — The timestamp.
- `state` — The state value.
- `serviceId` — The persistence service ID (may be `null`).

**Returns:** `Object`

##### `deleteItemData(String itemName, String startTime, String endTime, String serviceId)`

Deletes item data within a time range.

**Parameters:**
- `itemName` — The item name.
- `startTime` — Start timestamp.
- `endTime` — End timestamp.
- `serviceId` — The persistence service ID.

**Returns:** `Object`

---

### ProfileTypes

Provides methods to retrieve profile types.

#### Package & Constructor

```java
import io.github.michdo93.openhab.ProfileTypes;

ProfileTypes profileTypes = new ProfileTypes(client);
```

#### Methods

##### `getProfileTypes()`

Gets all available profile types.

**Returns:** `Object`

##### `getProfileTypes(String channelTypeUID, String itemType, String language)`

Gets profile types with filters.

**Parameters:**
- `channelTypeUID` — Filter by channel type UID (may be `null`).
- `itemType` — Filter by item type (may be `null`).
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

---

### Rules

Provides methods to manage openHAB rules.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Rules;

Rules rules = new Rules(client);
```

#### Methods

##### `getRules()`

Gets all rules.

**Returns:** `Object`

##### `getRules(String prefix, String tags, boolean summary, boolean staticDataOnly)`

Gets rules with filters.

**Parameters:**
- `prefix` — Filter by rule UID prefix (may be `null`).
- `tags` — Filter by tags (may be `null`).
- `summary` — Return summary only.
- `staticDataOnly` — Return only cached data.

**Returns:** `Object`

##### `createRule(String ruleDataJson)`

Creates a new rule.

**Parameters:**
- `ruleDataJson` — JSON object with the rule configuration.

**Returns:** `Object`

##### `getRule(String ruleUID)`

Gets a specific rule.

**Parameters:**
- `ruleUID` — The rule UID.

**Returns:** `Object`

##### `updateRule(String ruleUID, String ruleDataJson)`

Updates an existing rule.

**Parameters:**
- `ruleUID` — The rule UID.
- `ruleDataJson` — JSON object with the updated rule data.

**Returns:** `Object`

##### `deleteRule(String ruleUID)`

Deletes a rule.

**Parameters:**
- `ruleUID` — The rule UID.

**Returns:** `Object`

##### `getModule(String ruleUID, String moduleCategory, String moduleID)`

Gets a specific module of a rule.

**Parameters:**
- `ruleUID` — The rule UID.
- `moduleCategory` — The module category (`"triggers"`, `"conditions"`, `"actions"`).
- `moduleID` — The module ID.

**Returns:** `Object`

##### `getModuleConfig(String ruleUID, String moduleCategory, String moduleID)`

Gets the configuration of a module.

**Returns:** `Object`

##### `getModuleConfigParam(String ruleUID, String moduleCategory, String moduleID, String param)`

Gets a specific configuration parameter of a module.

**Parameters:**
- `param` — The parameter name.

**Returns:** `Object`

##### `setModuleConfigParam(String ruleUID, String moduleCategory, String moduleID, String param, String value)`

Sets a configuration parameter of a module.

**Parameters:**
- `param` — The parameter name.
- `value` — The new value.

**Returns:** `Object`

##### `getActions(String ruleUID)`

Gets all action modules of a rule.

**Returns:** `Object`

##### `getConditions(String ruleUID)`

Gets all condition modules of a rule.

**Returns:** `Object`

##### `getTriggers(String ruleUID)`

Gets all trigger modules of a rule.

**Returns:** `Object`

##### `getConfiguration(String ruleUID)`

Gets the configuration of a rule.

**Returns:** `Object`

##### `updateConfiguration(String ruleUID, String configJson)`

Updates the configuration of a rule.

**Parameters:**
- `configJson` — JSON object with the new configuration.

**Returns:** `Object`

##### `setRuleState(String ruleUID, boolean enable)`

Enables or disables a rule.

**Parameters:**
- `ruleUID` — The rule UID.
- `enable` — `true` to enable, `false` to disable.

**Returns:** `Object`

##### `enable(String ruleUID)`

Enables a rule. Convenience wrapper for `setRuleState(ruleUID, true)`.

**Returns:** `Object`

##### `disable(String ruleUID)`

Disables a rule. Convenience wrapper for `setRuleState(ruleUID, false)`.

**Returns:** `Object`

##### `runNow(String ruleUID)`

Executes a rule immediately.

**Parameters:**
- `ruleUID` — The rule UID.

**Returns:** `Object`

##### `runNow(String ruleUID, String contextJson)`

Executes a rule immediately with context data.

**Parameters:**
- `ruleUID` — The rule UID.
- `contextJson` — JSON object with context data (may be `null`).

**Returns:** `Object`

##### `simulateSchedule(String fromTime, String untilTime)`

Simulates the rule schedule between two timestamps.

**Parameters:**
- `fromTime` — Start timestamp.
- `untilTime` — End timestamp.

**Returns:** `Object`

---

### Services

Provides methods to manage openHAB configurable services.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Services;

Services services = new Services(client);
```

#### Methods

##### `getServices()`

Gets all configurable services.

**Returns:** `Object`

##### `getServices(String language)`

Gets services with language filter.

**Returns:** `Object`

##### `getService(String serviceId)`

Gets a specific service.

**Parameters:**
- `serviceId` — The service ID.

**Returns:** `Object`

##### `getService(String serviceId, String language)`

Gets a specific service with language filter.

**Returns:** `Object`

##### `getServiceConfig(String serviceId)`

Gets the configuration of a service.

**Parameters:**
- `serviceId` — The service ID.

**Returns:** `Object`

##### `updateServiceConfig(String serviceId, String configJson)`

Updates the configuration of a service.

**Parameters:**
- `serviceId` — The service ID.
- `configJson` — JSON object with the new configuration.

**Returns:** `Object`

##### `deleteServiceConfig(String serviceId)`

Deletes the configuration of a service.

**Parameters:**
- `serviceId` — The service ID.

**Returns:** `Object`

##### `getServiceContexts(String serviceId)`

Gets all contexts of a multi-context service.

**Parameters:**
- `serviceId` — The service ID.

**Returns:** `Object`

##### `getServiceContexts(String serviceId, String language)`

Gets service contexts with language filter.

**Returns:** `Object`

##### `getServiceContextConfig(String serviceId, String contextId)`

Gets the configuration of a service context.

**Parameters:**
- `serviceId` — The service ID.
- `contextId` — The context ID.

**Returns:** `Object`

##### `updateServiceContextConfig(String serviceId, String contextId, String configJson)`

Updates the configuration of a service context.

**Parameters:**
- `serviceId` — The service ID.
- `contextId` — The context ID.
- `configJson` — JSON object with the new configuration.

**Returns:** `Object`

##### `deleteServiceContextConfig(String serviceId, String contextId)`

Deletes the configuration of a service context.

**Parameters:**
- `serviceId` — The service ID.
- `contextId` — The context ID.

**Returns:** `Object`

---

### Sitemaps

Provides methods to interact with openHAB sitemaps.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Sitemaps;

Sitemaps sitemaps = new Sitemaps(client);
```

#### Methods

##### `getSitemaps()`

Gets all available sitemaps.

**Returns:** `Object`

##### `getSitemap(String sitemapName)`

Gets a specific sitemap.

**Parameters:**
- `sitemapName` — The sitemap name.

**Returns:** `Object`

##### `getSitemap(String sitemapName, String type, String jsonCallback, boolean includeHidden, String language)`

Gets a sitemap with options.

**Parameters:**
- `sitemapName` — The sitemap name.
- `type` — Subscription type (may be `null`).
- `jsonCallback` — JSONP callback name (may be `null`).
- `includeHidden` — Include hidden widgets.
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `getSitemapPage(String sitemapName, String pageId)`

Gets a specific page of a sitemap.

**Parameters:**
- `sitemapName` — The sitemap name.
- `pageId` — The page ID.

**Returns:** `Object`

##### `getSitemapPage(String sitemapName, String pageId, String subscriptionId, boolean includeHidden, String language)`

Gets a sitemap page with options.

**Returns:** `Object`

##### `getSitemapEvents(String subscriptionId)`

Gets sitemap events for a subscription as an SSE stream.

**Parameters:**
- `subscriptionId` — The subscription ID.

**Returns:** `SSEConnection`

##### `getSitemapEvents(String subscriptionId, String sitemapName, String pageId)`

Gets sitemap events filtered by sitemap and page.

**Parameters:**
- `subscriptionId` — The subscription ID.
- `sitemapName` — Filter by sitemap name (may be `null`).
- `pageId` — Filter by page ID (may be `null`).

**Returns:** `SSEConnection`

##### `createSubscription()`

Creates a new subscription for sitemap events.

**Returns:** `Object` — contains the subscription ID.

##### `updateSubscriptionPage(String subscriptionId, String pageId)`

Updates the page of an existing subscription.

**Parameters:**
- `subscriptionId` — The subscription ID.
- `pageId` — The new page ID.

**Returns:** `Object`

---

### Systeminfo

Provides methods to retrieve openHAB system information.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Systeminfo;

Systeminfo systeminfo = new Systeminfo(client);
```

#### Methods

##### `getSystemInfo()`

Gets general system information.

**Returns:** `Object`

##### `getUoMInfo()`

Gets units of measurement information.

**Returns:** `Object`

---

### Tags

Provides methods to manage openHAB semantic tags.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Tags;

Tags tags = new Tags(client);
```

#### Methods

##### `getTags()`

Gets all available semantic tags.

**Returns:** `Object`

##### `getTags(String language, String type)`

Gets semantic tags with language and type filter.

**Parameters:**
- `language` — Language for the response (may be `null`).
- `type` — Filter by type (may be `null`).

**Returns:** `Object`

##### `getTag(String tagId)`

Gets a specific semantic tag.

**Parameters:**
- `tagId` — The tag ID.

**Returns:** `Object`

##### `getTag(String tagId, String language)`

Gets a specific tag with language filter.

**Returns:** `Object`

##### `createTag(String tagJson)`

Creates a new semantic tag.

**Parameters:**
- `tagJson` — JSON object with the tag data.

**Returns:** `Object`

##### `updateTag(String tagId, String tagJson)`

Updates a semantic tag.

**Parameters:**
- `tagId` — The tag ID.
- `tagJson` — JSON object with the new tag data.

**Returns:** `Object`

##### `deleteTag(String tagId)`

Deletes a semantic tag.

**Parameters:**
- `tagId` — The tag ID.

**Returns:** `Object`

---

### Templates

Provides methods to retrieve rule templates.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Templates;

Templates templates = new Templates(client);
```

#### Methods

##### `getTemplates()`

Gets all available rule templates.

**Returns:** `Object`

##### `getTemplates(String language)`

Gets templates with language filter.

**Returns:** `Object`

##### `getTemplate(String templateUID)`

Gets a specific rule template.

**Parameters:**
- `templateUID` — The template UID.

**Returns:** `Object`

##### `getTemplate(String templateUID, String language)`

Gets a specific template with language filter.

**Returns:** `Object`

---

### ThingTypes

Provides methods to retrieve thing types.

#### Package & Constructor

```java
import io.github.michdo93.openhab.ThingTypes;

ThingTypes thingTypes = new ThingTypes(client);
```

#### Methods

##### `getThingTypes()`

Gets all available thing types.

**Returns:** `Object`

##### `getThingTypes(String bindingId, String language)`

Gets thing types filtered by binding and language.

**Parameters:**
- `bindingId` — Filter by binding ID (may be `null`).
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `getThingType(String thingTypeUID)`

Gets a specific thing type.

**Parameters:**
- `thingTypeUID` — The thing type UID.

**Returns:** `Object`

##### `getThingType(String thingTypeUID, String language)`

Gets a specific thing type with language filter.

**Returns:** `Object`

---

### Things

Provides methods to manage openHAB things.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Things;

Things things = new Things(client);
```

#### Methods

##### `getThings()`

Gets all things.

**Returns:** `Object`

##### `getThings(boolean summary, boolean staticDataOnly, String language)`

Gets things with options.

**Parameters:**
- `summary` — Return summary only.
- `staticDataOnly` — Return only cached data.
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `createThing(String thingDataJson)`

Creates a new thing.

**Parameters:**
- `thingDataJson` — JSON object with the thing configuration.

**Returns:** `Object`

##### `createThing(String thingDataJson, String language)`

Creates a new thing with language filter.

**Returns:** `Object`

##### `getThing(String thingUID)`

Gets a specific thing.

**Parameters:**
- `thingUID` — The thing UID.

**Returns:** `Object`

##### `getThing(String thingUID, String language)`

Gets a specific thing with language filter.

**Returns:** `Object`

##### `updateThing(String thingUID, String thingDataJson)`

Updates a thing.

**Parameters:**
- `thingUID` — The thing UID.
- `thingDataJson` — JSON object with the updated thing data.

**Returns:** `Object`

##### `updateThing(String thingUID, String thingDataJson, String language)`

Updates a thing with language filter.

**Returns:** `Object`

##### `deleteThing(String thingUID)`

Deletes a thing (non-forced).

**Parameters:**
- `thingUID` — The thing UID.

**Returns:** `Object`

##### `deleteThing(String thingUID, boolean force, String language)`

Deletes a thing with options.

**Parameters:**
- `thingUID` — The thing UID.
- `force` — Force deletion even if linked.
- `language` — Language for the response (may be `null`).

**Returns:** `Object`

##### `updateThingConfiguration(String thingUID, String configJson)`

Updates the configuration of a thing.

**Parameters:**
- `thingUID` — The thing UID.
- `configJson` — JSON object with the new configuration.

**Returns:** `Object`

##### `updateThingConfiguration(String thingUID, String configJson, String language)`

Updates the thing configuration with language filter.

**Returns:** `Object`

##### `getThingConfigStatus(String thingUID)`

Gets the configuration status of a thing.

**Parameters:**
- `thingUID` — The thing UID.

**Returns:** `Object`

##### `getThingConfigStatus(String thingUID, String language)`

Gets the configuration status with language filter.

**Returns:** `Object`

##### `setThingStatus(String thingUID, boolean enabled)`

Enables or disables a thing.

**Parameters:**
- `thingUID` — The thing UID.
- `enabled` — `true` to enable, `false` to disable.

**Returns:** `Object`

##### `setThingStatus(String thingUID, boolean enabled, String language)`

Sets the thing status with language filter.

**Returns:** `Object`

##### `enableThing(String thingUID)`

Enables a thing. Convenience wrapper for `setThingStatus(thingUID, true)`.

**Returns:** `Object`

##### `disableThing(String thingUID)`

Disables a thing. Convenience wrapper for `setThingStatus(thingUID, false)`.

**Returns:** `Object`

##### `updateThingFirmware(String thingUID, String firmwareVersion)`

Updates the firmware of a thing.

**Parameters:**
- `thingUID` — The thing UID.
- `firmwareVersion` — The firmware version to install.

**Returns:** `Object`

##### `updateThingFirmware(String thingUID, String firmwareVersion, String language)`

Updates the firmware with language filter.

**Returns:** `Object`

##### `getThingFirmwareStatus(String thingUID)`

Gets the firmware update status of a thing.

**Parameters:**
- `thingUID` — The thing UID.

**Returns:** `Object`

##### `getThingFirmwareStatus(String thingUID, String language)`

Gets the firmware status with language filter.

**Returns:** `Object`

##### `getThingFirmwares(String thingUID)`

Gets all available firmware versions for a thing.

**Parameters:**
- `thingUID` — The thing UID.

**Returns:** `Object`

##### `getThingFirmwares(String thingUID, String language)`

Gets firmware versions with language filter.

**Returns:** `Object`

##### `getThingStatus(String thingUID)`

Gets the status of a thing.

**Parameters:**
- `thingUID` — The thing UID.

**Returns:** `Object`

##### `getThingStatus(String thingUID, String language)`

Gets the thing status with language filter.

**Returns:** `Object`

---

### Transformations

Provides methods to manage openHAB transformations.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Transformations;

Transformations transformations = new Transformations(client);
```

#### Methods

##### `getTransformations()`

Gets all transformations.

**Returns:** `Object`

##### `getTransformation(String uid)`

Gets a specific transformation.

**Parameters:**
- `uid` — The transformation UID.

**Returns:** `Object`

##### `updateTransformation(String uid, String transformationJson)`

Updates a transformation.

**Parameters:**
- `uid` — The transformation UID.
- `transformationJson` — JSON object with the new transformation data.

**Returns:** `Object`

##### `deleteTransformation(String uid)`

Deletes a transformation.

**Parameters:**
- `uid` — The transformation UID.

**Returns:** `Object`

##### `getTransformationServices()`

Gets all available transformation services.

**Returns:** `Object`

---

### UI

Provides methods to manage UI components and tiles.

#### Package & Constructor

```java
import io.github.michdo93.openhab.UI;

UI ui = new UI(client);
```

#### Methods

##### `getUITiles()`

Gets all registered UI tiles.

**Returns:** `Object`

##### `getUITile(String id)`

Gets a specific UI tile.

**Parameters:**
- `id` — The tile ID.

**Returns:** `Object`

##### `addOrUpdateUITile(String id, String tileJson)`

Adds or updates a UI tile.

**Parameters:**
- `id` — The tile ID.
- `tileJson` — JSON object with the tile data.

**Returns:** `Object`

##### `removeUITile(String id)`

Removes a UI tile.

**Parameters:**
- `id` — The tile ID.

**Returns:** `Object`

##### `getRegisteredUIComponents(String namespace)`

Gets all UI components in a namespace.

**Parameters:**
- `namespace` — The namespace.

**Returns:** `Object`

##### `getRegisteredUIComponent(String namespace, String componentUID)`

Gets a specific UI component.

**Parameters:**
- `namespace` — The namespace.
- `componentUID` — The component UID.

**Returns:** `Object`

##### `addRegisteredUIComponent(String namespace, String componentJson)`

Adds a UI component to a namespace.

**Parameters:**
- `namespace` — The namespace.
- `componentJson` — JSON object with the component data.

**Returns:** `Object`

##### `updateRegisteredUIComponent(String namespace, String componentUID, String componentJson)`

Updates a UI component.

**Parameters:**
- `namespace` — The namespace.
- `componentUID` — The component UID.
- `componentJson` — JSON object with the new component data.

**Returns:** `Object`

##### `removeRegisteredUIComponent(String namespace, String componentUID)`

Removes a UI component.

**Parameters:**
- `namespace` — The namespace.
- `componentUID` — The component UID.

**Returns:** `Object`

---

### UUID

Provides a method to retrieve the openHAB instance UUID.

#### Package & Constructor

```java
import io.github.michdo93.openhab.UUID;

UUID uuid = new UUID(client);
```

#### Methods

##### `getUUID()`

Gets the UUID of the openHAB instance.

**Returns:** `Object`

```java
Object id = uuid.getUUID();
System.out.println(id);
```

---

### Voice

Provides methods to interact with the openHAB voice system.

#### Package & Constructor

```java
import io.github.michdo93.openhab.Voice;

Voice voice = new Voice(client);
```

#### Methods

##### `getVoices()`

Gets all available voices.

**Returns:** `Object`

##### `getDefaultVoice()`

Gets the default voice.

**Returns:** `Object`

##### `say(String text, String voiceId, String sinkId, Integer volume)`

Speaks text aloud.

**Parameters:**
- `text` — The text to speak.
- `voiceId` — The voice ID.
- `sinkId` — The audio output ID.
- `volume` — Volume level (may be `null` for default).

**Returns:** `Object`

##### `say(String text)`

Speaks text aloud using the default voice and sink.

**Parameters:**
- `text` — The text to speak.

**Returns:** `Object`

```java
voice.say("Hello from openHAB!");
voice.say("Good morning!", "voicerss:en-us", "javasound:sink:default", 80);
```

##### `getInterpreters()`

Gets all available human language interpreters.

**Returns:** `Object`

##### `getInterpreters(String language)`

Gets interpreters with language filter.

**Returns:** `Object`

##### `getInterpreter(String hliId)`

Gets a specific interpreter.

**Parameters:**
- `hliId` — The interpreter ID.

**Returns:** `Object`

##### `getInterpreter(String hliId, String language)`

Gets a specific interpreter with language filter.

**Returns:** `Object`

##### `interpret(String text)`

Sends text to the default human language interpreter.

**Parameters:**
- `text` — The text to interpret.

**Returns:** `Object`

##### `interpret(String text, String hliIds, String language)`

Sends text to multiple interpreters.

**Parameters:**
- `text` — The text to interpret.
- `hliIds` — Comma-separated list of interpreter IDs.
- `language` — The language of the text (may be `null`).

**Returns:** `Object`

##### `interpret(String hliId, String text, String language, ...)`

Sends text to a specific interpreter with additional options.

**Returns:** `Object`

##### `getDialogs()`

Gets all active dialogs.

**Returns:** `Object`

##### `startDialog(String sourceId, String ksId, String sttId, String ttsId, String voiceId, String hliIds, String sinkId, String keyword, String listeningItem)`

Starts dialog processing for an audio source.

**Parameters:**
- `sourceId` — The audio source ID.
- `ksId` — Keyword spotter ID (may be `null`).
- `sttId` — Speech-to-text ID (may be `null`).
- `ttsId` — Text-to-speech ID (may be `null`).
- `voiceId` — Voice ID (may be `null`).
- `hliIds` — Comma-separated interpreter IDs (may be `null`).
- `sinkId` — Audio output ID (may be `null`).
- `keyword` — Keyword to start the dialog (may be `null`).
- `listeningItem` — Item name to listen to (may be `null`).

**Returns:** `Object`

```java
voice.startDialog(
    "javasound:source:microphone",
    null,
    "googlestt",
    "googletts",
    "google:en-US:en-US-Wavenet-A",
    null, null, null, null
);
```

##### `stopDialog(String sourceId)`

Stops dialog processing for an audio source.

**Parameters:**
- `sourceId` — The audio source ID.

**Returns:** `Object`

##### `listenAndAnswer(String sourceId, String sttId, String ttsId, String voiceId, String hliIds, String sinkId, String listeningItem)`

Executes a single listen-and-answer dialog without keyword spotting.

**Parameters:**
- `sourceId` — The audio source ID.
- `sttId` — The speech-to-text ID.
- `ttsId` — The text-to-speech ID.
- `voiceId` — The voice ID.
- `hliIds` — Comma-separated interpreter IDs (may be `null`).
- `sinkId` — Audio output ID (may be `null`).
- `listeningItem` — Item name to listen to (may be `null`).

**Returns:** `Object`

---

## Java vs. Python — Key Differences

| Topic | Java | Python |
|---|---|---|
| Package manager | Maven / JitPack / GitHub Packages | PyPI (`pip`) |
| Import | `import io.github.michdo93.openhab.Items;` | `from openhab import Items` |
| Constructor | `new Items(client)` | `Items(client)` |
| Error handling | Checked exception `OpenHABException` | `try/except requests.exceptions.*` |
| Return type | `Object` (cast to `String` or `Map`) | `dict`, `list`, or `str` |
| JSON parsing | External library (Gson, Jackson, org.json) | Built-in `json.loads()` |
| SSE | `SSEConnection` (Iterable, try-with-resources) | `response.iter_lines()` |
| Async | Not applicable — synchronous only | `AsyncOpenHABClient` + `aiohttp` |
| Method overloads | Yes — short and full-parameter variants | Default parameter values |
| Null parameters | Pass `null` explicitly | Omit or use `None` |
| Config data | JSON `String` (e.g. `"{\"state\":\"ON\"}"`) | Python `dict` |

---

## Contributing

Contributions are welcome! Please create an issue or pull request to suggest changes.

### How to contribute:
1. Fork the repository.
2. Create a new branch:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. Commit your changes:
   ```bash
   git commit -m "Add your feature description"
   ```
4. Push to the branch:
   ```bash
   git push origin feature/your-feature-name
   ```
5. Open a pull request.

Please ensure your code compiles with Java 11+, includes no external dependencies, and follows the existing code style.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
