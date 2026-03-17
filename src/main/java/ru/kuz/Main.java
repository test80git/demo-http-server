package ru.kuz;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = null;
        int port = 8189;
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Сервер запущен на порту: " + port);
            Socket socket = serverSocket.accept();
            System.out.println("Клиент подключился");
            // в браузере выполнить http://localhost:8189/
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            assert serverSocket != null;
            serverSocket.close();
        }

    }

}
