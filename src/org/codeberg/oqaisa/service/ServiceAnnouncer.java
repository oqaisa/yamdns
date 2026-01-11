package org.codeberg.oqaisa.service;

import org.codeberg.oqaisa.api.ServiceInfo;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Timer;
import java.util.TimerTask;


public class ServiceAnnouncer {
    private boolean isAnnouncing = false;
    private final long announceDelay;
    private Timer announceTimer;
    private ServiceInfo thisService;

    public ServiceAnnouncer(ServiceInfo info,long announceDelay){
        thisService = info;
        this.announceDelay = announceDelay;
    }


    public void startAnnouncing(String serviceName,String serviceType,int port){
        if (!isAnnouncing) {
            isAnnouncing = true;
            TimerTask announceServiceTask = new TimerTask() {
                @Override
                public void run() {
                 // Sende Announce Msg
                }
            };
            announceTimer = new Timer("announceTimer");
            announceTimer.scheduleAtFixedRate(announceServiceTask,0,announceDelay);

        }

    }

    public void stopAnnouncing(){
        if (isAnnouncing && announceTimer != null && thisService != null){
            announceTimer.cancel();
            announceTimer = null;
            thisService = null;
            isAnnouncing = false;
        }
    }

    public boolean isAnnouncing(){
        return isAnnouncing;
    }



}

