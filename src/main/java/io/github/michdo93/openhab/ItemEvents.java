package io.github.michdo93.openhab;

/** openHAB Item Events SSE API. */
public class ItemEvents {

    private final OpenHABClient client;

    public ItemEvents(OpenHABClient client) { this.client = client; }

    private SSEConnection sse(String topic) throws OpenHABException {
        return client.executeSSE(client.getBaseUrl() + "/rest/events?topics=" + topic);
    }

    public SSEConnection ItemEvent()                                            throws OpenHABException { return sse("openhab/items"); }
    public SSEConnection ItemAddedEvent()                                       throws OpenHABException { return ItemAddedEvent("*"); }
    public SSEConnection ItemAddedEvent(String itemName)                        throws OpenHABException { return sse("openhab/items/" + itemName + "/added"); }
    public SSEConnection ItemRemovedEvent()                                     throws OpenHABException { return ItemRemovedEvent("*"); }
    public SSEConnection ItemRemovedEvent(String itemName)                      throws OpenHABException { return sse("openhab/items/" + itemName + "/removed"); }
    public SSEConnection ItemUpdatedEvent()                                     throws OpenHABException { return ItemUpdatedEvent("*"); }
    public SSEConnection ItemUpdatedEvent(String itemName)                      throws OpenHABException { return sse("openhab/items/" + itemName + "/updated"); }
    public SSEConnection ItemCommandEvent()                                     throws OpenHABException { return ItemCommandEvent("*"); }
    public SSEConnection ItemCommandEvent(String itemName)                      throws OpenHABException { return sse("openhab/items/" + itemName + "/command"); }
    public SSEConnection ItemStateEvent()                                       throws OpenHABException { return ItemStateEvent("*"); }
    public SSEConnection ItemStateEvent(String itemName)                        throws OpenHABException { return sse("openhab/items/" + itemName + "/state"); }
    public SSEConnection ItemStatePredictedEvent()                              throws OpenHABException { return ItemStatePredictedEvent("*"); }
    public SSEConnection ItemStatePredictedEvent(String itemName)               throws OpenHABException { return sse("openhab/items/" + itemName + "/statepredicted"); }
    public SSEConnection ItemStateChangedEvent()                                throws OpenHABException { return ItemStateChangedEvent("*"); }
    public SSEConnection ItemStateChangedEvent(String itemName)                 throws OpenHABException { return sse("openhab/items/" + itemName + "/statechanged"); }
    public SSEConnection GroupItemStateChangedEvent(String itemName,
                                                    String memberName)          throws OpenHABException { return sse("openhab/items/" + itemName + "/" + memberName + "/statechanged"); }
}
