package org.codeberg.oqaisa.main;

import org.codeberg.oqaisa.api.MDnsClient;
import org.codeberg.oqaisa.api.ServiceInfo;
import org.codeberg.oqaisa.api.ServiceListener;
import org.codeberg.oqaisa.service.ServiceRegistry;

public class Main {

    public static void main(String[] args){
        MDnsClient mdnsclient = new MDnsClient(60000L,60000L);
        ServiceListener listener = new ServiceListener() {
            @Override
            public void serviceAdded(ServiceInfo info) {
                System.out.println("Service Gefunden " + info.getServiceName());
            }

            @Override
            public void serviceRemoved(ServiceInfo info) {
                System.out.println("Service verschwunden " + info.getServiceName());
            }
        };
        mdnsclient.discoverServices("_socket._udp.local",listener);

    }
}
