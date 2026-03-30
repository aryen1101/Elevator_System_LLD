package interfaces;

import requests.ExternalRequest;

public interface Dispatcher {
    void submitExternalRequest(ExternalRequest request);
    void handleEmergency(int elevatorId);
}
