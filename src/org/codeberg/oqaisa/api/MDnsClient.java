package org.codeberg.oqaisa.api;

import org.codeberg.oqaisa.service.ServiceAnnouncer;
import org.codeberg.oqaisa.service.ServiceRegistry;
import org.codeberg.oqaisa.service.ServiceResolver;

public class MDnsClient {
    ServiceRegistry registry;
    ServiceResolver resolver;
    ServiceAnnouncer announcer;
    long scanDelay;
    long announceDelay;

    public MDnsClient(long scanDelay, long announceDelay){
        this.scanDelay = scanDelay;
        this.announceDelay = announceDelay;

    }

    public void discoverServices(ServiceListener listener){
        registry = new ServiceRegistry(listener);
        resolver = new ServiceResolver(registry,scanDelay);
        resolver.startDiscover();
    }
    public void discoverServices(String serviceType,ServiceListener listener){
        registry = new ServiceRegistry(listener);
        resolver = new ServiceResolver(serviceType,registry,scanDelay);
        resolver.startDiscover();
    }

    public void announceService(ServiceInfo info){
        announcer = new ServiceAnnouncer(info,announceDelay);

    }


    public void stopDiscovery(){
        if (resolver != null && resolver.isDiscovering()){
            resolver.stopDiscover();
        }
    }

    public void stopAnnouncing(ServiceInfo info){
        if (announcer != null && announcer.isAnnouncing()){
            announcer.stopAnnouncing();
        }
    }

}
