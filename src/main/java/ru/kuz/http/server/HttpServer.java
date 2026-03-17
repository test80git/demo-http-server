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
                try (Socket socket = serverSocket.accept()) {
                    System.out.println("Клиент подключился");
                    // в браузере выполнить http://localhost:8189/

                    // Вычитываем запрос от клиента
                    byte[] buffer = new byte[8192];
                    int read = socket.getInputStream().read(buffer);
                    System.out.println(read);
                    String request = new String(buffer, 0, read);
                    System.out.println(request);

                    // Отправляем ответ клиенту
                    String response = """
                                      HTTP/1.1 200 OK\r\n 
                                      Content-Type: text/html\r\n
                                      \r\n
                                      <html><body><h1>Hello World!</h1></body></html>
                                      """;
                    socket.getOutputStream().write(response.getBytes());

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}
