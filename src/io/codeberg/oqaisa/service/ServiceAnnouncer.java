package io.codeberg.oqaisa.service;

import io.codeberg.oqaisa.api.ServiceInfo;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.logging.Logger;


public class ServiceAnnouncer {
    private boolean isAnnouncing = false;
    private final ServiceRegistry registry;
    private final long announceDelay;
    private Timer announceTimer;
    private ServiceInfo thisService;

    public ServiceAnnouncer(ServiceRegistry registry,long announceDelay){
        this.registry = registry;
        this.announceDelay = announceDelay;
    }


    public void startAnnouncing(String serviceName,String serviceType,int port){
        if (!isAnnouncing) {
            isAnnouncing = true;
            try {
                InetAddress host = Inet4Address.getLocalHost();
                thisService = new ServiceInfo(serviceName, serviceType, host.getHostName(), port, host.getHostAddress());
                registry.addService(thisService);

                TimerTask announceServiceTask = new TimerTask() {
                    @Override
                    public void run() {
                     // Sende Announce Msg
                    }
                };
                announceTimer = new Timer("announceTimer");
                announceTimer.scheduleAtFixedRate(announceServiceTask,0,announceDelay);

            } catch (UnknownHostException e) {
                isAnnouncing = false;
                System.err.println("Failed to announce host");
            }
        }

    }

    public void stopAnnouncing(){
        if (isAnnouncing && announceTimer != null && thisService != null){
            announceTimer.cancel();
            registry.removeService(thisService);
            announceTimer = null;
            thisService = null;
            isAnnouncing = false;
        }
    }

    public boolean isAnnouncing(){
        return isAnnouncing;
    }



}

