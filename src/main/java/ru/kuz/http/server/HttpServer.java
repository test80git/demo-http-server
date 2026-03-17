package ru.kuz.http.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class HttpServer {
    private final int port;

    public HttpServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер запущен на порту: " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(() -> {
                    try (socket) {
                        readWriteByte(socket);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }).start();
            }
        }
    }

    private void readWriteByte(Socket socket) throws IOException {
        // Вычитываем запрос от клиента
        byte[] buffer = new byte[8192];
        int read = socket.getInputStream().read(buffer);
        System.out.println(read);
        String request = new String(buffer, 0, read);
        System.out.println(request);

        // Отправляем ответ клиенту
        String body = "<html><body><h1>Hello World!</h1></body></html>";
        String response = "HTTP/1.1 200 OK\r\n" +
                          "Content-Type: text/html\r\n" +
                          "Content-Length: " + body.length() + "\r\n" +
                          "\r\n" +
                          body;
        socket.getOutputStream().write(response.getBytes());
    }

}
