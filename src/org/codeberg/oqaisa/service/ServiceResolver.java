    package org.codeberg.oqaisa.service;

    import org.codeberg.oqaisa.api.ServiceInfo;

    import java.util.Timer;
    import java.util.TimerTask;

    public class ServiceResolver {
        private final ServiceRegistry registry;
        private boolean isDiscovering = false;
        private Timer scanNetworkTimer;
        private final long scanDelay;
        private String serviceType = null;

        public ServiceResolver(String serviceType,ServiceRegistry registry,long scanDelay){
            this.registry = registry;
            this.scanDelay = scanDelay;
            this.serviceType = serviceType;
        }

        public ServiceResolver(ServiceRegistry registry,long scanDelay){
            this.registry = registry;
            this.scanDelay = scanDelay;
            this.serviceType = null;
        }

        public void startDiscover(){
            if (!isDiscovering){
                isDiscovering = true;

                TimerTask scanNetworkTask = new TimerTask(){
                    @Override
                    public void run(){
                        ServiceInfo info = new ServiceInfo("DummyService","_socket._udp.local","localhost",8080,"127.0.0.1");
                        if (serviceType == null || info.getServiceType().equals(serviceType)){
                            registry.addService(info);
                            registry.removeService(info);
                        }


                    }
                };
                scanNetworkTimer = new Timer("scanNetworkTimer");
                scanNetworkTimer.scheduleAtFixedRate(scanNetworkTask,0,scanDelay);

            }
        }

        public void stopDiscover(){
            if (isDiscovering){
                isDiscovering = false;
                scanNetworkTimer.cancel();
                scanNetworkTimer = null;
            }
        }


        public boolean isDiscovering(){
            return isDiscovering;
        }
    }
