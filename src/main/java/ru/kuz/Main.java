package ru.kuz;

import ru.kuz.http.server.HttpServer;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = new HttpServer(8189, 8);
        // Добавляем хуки для корректного завершения
        Runtime.getRuntime().addShutdownHook(new Thread(server::shutdown));
        try {
            server.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
