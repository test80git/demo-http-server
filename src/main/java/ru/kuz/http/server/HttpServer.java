package ru.kuz.http.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class HttpServer {
    private final int port;
    private ExecutorService threadPool;

    public HttpServer(int port, int poolSize) {
        this.port = port;
        this.threadPool = Executors.newFixedThreadPool(poolSize);

        if (threadPool instanceof ThreadPoolExecutor) {
            ThreadPoolExecutor tpe = (ThreadPoolExecutor) threadPool;
            System.out.println("? СОЗДАН ПУЛ ПОТОКОВ:");
            System.out.println("   - Размер пула: " + poolSize);
            System.out.println("   - Активных потоков: " + tpe.getActiveCount());
            System.out.println("   - Завершенных задач: " + tpe.getCompletedTaskCount());
        }
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер запущен на порту: " + port);

            int clientCounter = 0;

            while (true) {
                Socket socket = serverSocket.accept();
                clientCounter++; // ? ВАЖНО! Увеличиваем счетчик

                // Логируем подключение в MAIN потоке
                logClientConnection(clientCounter, socket);

                // Отправляем задачу в пул потоков
                int finalClientCounter = clientCounter;
                threadPool.execute(() -> handleClient(socket, finalClientCounter));
            }
        }
    }

    private void handleClient(Socket socket, int clientNumber) {
        String threadName = Thread.currentThread().getName();

        System.out.println(" КЛIЕНТ - " + clientNumber + " ОБРАБАТЫВАЕТСЯ В ПОТОКЕ: " + threadName);

        try (socket) {
            // Читаем запрос
            byte[] buffer = new byte[8192];
            int bytesRead = socket.getInputStream().read(buffer);
            HttpRequest request = null;
            if (bytesRead > 0) {
                String rawRequest = new String(buffer, 0, bytesRead);
                request = new HttpRequest(rawRequest);
                request.print(false);
            }
            String response = null;
            if (request.getUri().equals("/hello")) {
                // Отправляем ответ
                String body = "<html><body><h1>Hello World!</h1><p>Client #" + clientNumber + "</p></body></html>";
                response = "HTTP/1.1 200 OK\r\n" +
                           "Content-Type: text/html\r\n" +
                           "Content-Length: " + body.length() + "\r\n" +
                           "\r\n" +
                           body;
                socket.getOutputStream().write(response.getBytes());
                socket.getOutputStream().flush();
            }
          else if (request.getUri().equals("/calculator")) {
                // Отправляем ответ
                String body = "<html><body><h1>1 + 2 = 3</h1><p>Client #" + clientNumber + "</p></body></html>";
                response = "HTTP/1.1 200 OK\r\n" +
                           "Content-Type: text/html\r\n" +
                           "Content-Length: " + body.length() + "\r\n" +
                           "\r\n" +
                           body;
                socket.getOutputStream().write(response.getBytes());
                socket.getOutputStream().flush();
            }
           else if (request.getUri().equals("/favicon.ico")) {
                response = "HTTP/1.1 200 OK\r\n" +
                           "Content-Type: text/html\r\n" ;

                socket.getOutputStream().write(response.getBytes());
                socket.getOutputStream().flush();
            }
           else {
                String body = "<html><body><h1>Not Found</h1><p>Client #" + clientNumber + "</p></body></html>";

                response = "HTTP/1.1 404 NOT FOUND\r\n" +
                           "Content-Type: text/html\r\n" +
                           "Content-Length: " + body.length() + "\r\n" +
                           "\r\n" +
                           body;

                socket.getOutputStream().write(response.getBytes());
                socket.getOutputStream().flush();
            }

            System.out.println("      -  Ответ отправлен клиенту #" + clientNumber);

        } catch (IOException e) {
            System.err.println("      -  Ошибка при обработке клиента #" + clientNumber + ": " + e.getMessage());
        }

        System.out.println("      -  Поток " + threadName + " завершил обработку клиента #" + clientNumber);
    }

    private void logClientConnection(int clientNumber, Socket socket) {
        String clientAddress = socket.getInetAddress().getHostAddress();
        System.out.println("\n CLIENT #" + clientNumber + " ПОДКЛЮЧIЛСЯ:");
        System.out.println("   - Адрес: " + clientAddress);
        System.out.println("   - Порт: " + socket.getPort());
        System.out.println("   - Принят в потоке: " + Thread.currentThread().getName());
    }

    public void shutdown() {
        System.out.println("\n Останавливаем сервер...");
        threadPool.shutdown();
        try {
            if (!threadPool.awaitTermination(5, TimeUnit.SECONDS)) {
                threadPool.shutdownNow();
            }
        } catch (InterruptedException e) {
            threadPool.shutdownNow();
        }
        System.out.println(" Сервер остановлен");
    }
}