    package org.codeberg.oqaisa.service;

    import org.codeberg.oqaisa.api.ServiceInfo;

    import java.util.Timer;
    import java.util.TimerTask;

    public class ServiceResolver {
        private final ServiceRegistry registry;
        private boolean isDiscovering = false;
        private Timer scanNetworkTimer;
        private final long scanDelay;

        public ServiceResolver(ServiceRegistry registry,long scanDelay){
            this.registry = registry;
            this.scanDelay = scanDelay;
        }

        public void startDiscover(){
            if (!isDiscovering){
                isDiscovering = true;

                TimerTask scanNetworkTask = new TimerTask(){
                    @Override
                    public void run(){
                        ServiceInfo dummy = new ServiceInfo("DummyService","_socket._udp","localhost",8080,"127.0.0.1");
                        registry.addService(dummy);

                        registry.removeService(dummy);
                        //registry.addService()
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
