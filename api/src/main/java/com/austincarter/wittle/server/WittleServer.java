package com.austincarter.wittle.server;

import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;

public class WittleServer {

    private final int port;
    private final int requestBacklog;

    public WittleServer(int port) {
        this.port = port;
        this.requestBacklog = 100;
    }

    public void start() throws Exception {

        HttpServer wittleServer = HttpServer.create(new InetSocketAddress(this.port), requestBacklog);

        wittleServer.createContext("/health", exchange -> {
            String response = "OK";
            exchange.sendResponseHeaders(200, response.length());
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        wittleServer.start();

        System.out.println("Wittle server is ready on port:" + this.port);
    }

    
}
