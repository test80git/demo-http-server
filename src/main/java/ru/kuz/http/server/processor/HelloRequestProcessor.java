package ru.kuz.http.server.processor;

import ru.kuz.http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HelloRequestProcessor implements RequestProcessor {
    @Override
    public void execute(HttpRequest request, OutputStream output) throws IOException {
        // Отправляем ответ
        String body = "<html><body><h1>Hello Servlet</h1></body></html>";
        String response = "HTTP/1.1 200 OK\r\n" +
                          "Content-Type: text/html\r\n" +
                          "Content-Length: " + body.length() + "\r\n" +
                          "\r\n" +
                          body;
        output.write(response.getBytes(StandardCharsets.UTF_8));
        output.flush();
    }

}
