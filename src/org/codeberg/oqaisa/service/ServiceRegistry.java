package org.codeberg.oqaisa.service;

import org.codeberg.oqaisa.api.ServiceInfo;
import org.codeberg.oqaisa.api.ServiceListener;

import java.util.HashSet;

public class ServiceRegistry {

    private HashSet<ServiceInfo> discoveredServices;
    private ServiceListener listener;

    public ServiceRegistry(ServiceListener listener){
        discoveredServices = new HashSet<ServiceInfo>();
        this.listener = listener;
    }

    public boolean addService(ServiceInfo info){
        if (discoveredServices.add(info)) {
            listener.serviceAdded(info);
            return true;
        }
        return false;
    }


    public boolean removeService(ServiceInfo info){
        if (discoveredServices.remove(info)){
            listener.serviceRemoved(info);
            return true;
        }
        return false;
    }

    public HashSet<ServiceInfo> getServices(){
        return new HashSet<>(discoveredServices);
    }



}
