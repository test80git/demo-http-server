package ru.kuz.http.server;

import ru.kuz.http.server.processor.CalculatorRequestProcessor;
import ru.kuz.http.server.processor.FaviconRequestProcessor;
import ru.kuz.http.server.processor.HelloRequestProcessor;
import ru.kuz.http.server.processor.NotFoundRequestProcessor;
import ru.kuz.http.server.processor.RequestProcessor;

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
    private RequestProcessor helloProcessor;
    private RequestProcessor calculateProcessor;
    private RequestProcessor notFoundProcessor;
    private RequestProcessor faviconProcessor;

    public HttpServer(int port, int poolSize) {
        this.port = port;
        this.threadPool = Executors.newFixedThreadPool(poolSize);
        this.helloProcessor = new HelloRequestProcessor();
        this.calculateProcessor = new CalculatorRequestProcessor();
        this.notFoundProcessor = new NotFoundRequestProcessor();
        this.faviconProcessor = new FaviconRequestProcessor();

        if (threadPool instanceof ThreadPoolExecutor) {
            ThreadPoolExecutor tpe = (ThreadPoolExecutor) threadPool;
        }
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер запущен на порту: " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                // Отправляем задачу в пул потоков
                threadPool.execute(() -> handleClient(socket));
            }
        }
    }

    private void handleClient(Socket socket) {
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

            if (request.getUri().equals("/hello")) {
                helloProcessor.execute(request, socket.getOutputStream());
            } else if (request.getUri().equals("/calculator")) {
                calculateProcessor.execute(request, socket.getOutputStream());
            } else if (request.getUri().equals("/favicon.ico")) {
                faviconProcessor.execute(request, socket.getOutputStream());
            } else {
                notFoundProcessor.execute(request, socket.getOutputStream());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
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
