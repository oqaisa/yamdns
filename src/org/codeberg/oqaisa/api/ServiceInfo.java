package org.codeberg.oqaisa.api;

public class ServiceInfo {

    private final String serviceName;
    private final String serviceType;
    private final String hostname;
    private final int port;
    private final String ipv4Address;

    public ServiceInfo(String name,String type,String hostname,int port, String ip){
        serviceName = name;
        serviceType = type;
        this.hostname = hostname;
        this.port = port;
        ipv4Address = ip;

    }



    public String getServiceName(){
        return serviceName;
    }
    public String getHostname(){
        return hostname;
    }
    public String getServiceType(){
        return serviceType;
    }
    public int getPort(){
        return port;
    }

    public String getIpv4Address(){
        return ipv4Address;
    }

    @Override
    public String toString(){
        return serviceName + "(" + serviceType + ")" + ":" + port;
    }
}

