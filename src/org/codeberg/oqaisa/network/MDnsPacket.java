package org.codeberg.oqaisa.network;

import org.codeberg.oqaisa.api.ServiceInfo;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.function.DoubleConsumer;

public class MDnsPacket {
    public void sendAnnouncement(ServiceInfo info) throws IOException {
        ByteArrayOutputStream packet = new ByteArrayOutputStream();
        // HEADER (12 BYTES)
        packet.write(0x00); // Transaction ID
        packet.write(0x00); // Transaction ID
        packet.write(0x84); // Flags
        packet.write(0x00); // Flags
        packet.write(0x00); // Questions Count
        packet.write(0x00); // Questions Count
        packet.write(0x00); // Answer Count
        packet.write(0x03); // Answer Count
        packet.write(0x00); // Authority Count
        packet.write(0x00); // Authority Count
        packet.write(0x00); // Additional Count
        packet.write(0x00); // Additional Count

        // BODY

        // PTR 0x000C
        for ( String label : info.getServiceType().split("\\.")){
            packet.write(label.length());
            packet.write(label.getBytes(StandardCharsets.UTF_8));
        }
        packet.write(0x00);

        packet.write(0x00);
        packet.write(0x0C);

        packet.write(0x0);
        packet.write(0x01);
        // TTL
        packet.write(0x0);
        packet.write(0x0);
        packet.write(0x0);
        packet.write(0x3C);


        // RDLENGTH
        packet.write("MyService.".length() + info.getServiceType().length() + ("MyService." + info.getServiceType()).split("\\.").length);



        // SRV 0x0021



        // A ( IPV4 )
        // HOSTNAME
        for (String label : (info.getHostname() + ".local").split("\\.")){
            packet.write(label.length());
            packet.write(label.getBytes(StandardCharsets.UTF_8));
        }
        packet.write(0x00); // null terminiert

        // TYPE
        packet.write(0x00);
        packet.write(0x01);

        //CLASS
        packet.write(0x0);
        packet.write(0x01);

        // TTL
        packet.write(0x0);
        packet.write(0x0);
        packet.write(0x0);
        packet.write(0x3C);

        // RDLENGTH
        packet.write(0x00);
        packet.write(0x04);

        //RDATA
        String[] octets = info.getIpv4Address().split("\\.");
        for (String octet : octets){
            packet.write(Integer.parseInt(octet));
        }









    }

    // Not Implemented IDK if I ever will
    // Method to send non-authorized answers
    public void sendReply(ServiceInfo info){}
}
