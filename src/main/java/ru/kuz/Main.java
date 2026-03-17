package ru.kuz;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = null;
        Socket socket = null;
        int port = 8189;
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Сервер запущен на порту: " + port);
            socket = serverSocket.accept();
            System.out.println("Клиент подключился");
            // в браузере выполнить http://localhost:8189/

            // Вычитываем запрос от клиента
            byte[] buffer = new byte[8192];
            int read = socket.getInputStream().read(buffer);
            System.out.println(read);
            String request = new String(buffer, 0, read);
            System.out.println(request);

            // Отправляем ответ клиенту
            String response = "HTTP/1.1 200 OK\r\n"+
                              "Content-Type: text/html\r\n"+
                              "\r\n"+
                              "<html><body><h1>Hello World!</h1></body></html>";
            socket.getOutputStream().write(response.getBytes());

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            assert serverSocket != null;
            assert socket != null;
            socket.close();
            serverSocket.close();
        }

    }

}
