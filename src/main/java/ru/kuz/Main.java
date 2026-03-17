package ru.kuz;

import ru.kuz.http.server.HttpServer;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = new HttpServer(8189);
        server.start();
    }

}
