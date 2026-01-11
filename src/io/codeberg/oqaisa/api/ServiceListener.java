package io.codeberg.oqaisa.api;

public interface ServiceListener {
    void serviceAdded(ServiceInfo info);
    void serviceRemoved(ServiceInfo info);
}
