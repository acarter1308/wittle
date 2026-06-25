package com.austincarter.wittle;

import com.austincarter.wittle.server.WittleServer;

public class Wittle {

    public static void main(String[] args) {
        runWittleServer();
    }

    private static void runWittleServer() {
        WittleServer wittleServer = new WittleServer(9000);
        
        try {
            wittleServer.start();
        } catch(Exception e) {
            System.out.println("Error starting wittle server");
        }
    }
}