package ru.kuz.http.server.processor;

import ru.kuz.http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class FaviconRequestProcessor implements RequestProcessor {
    @Override
    public void execute(HttpRequest request, OutputStream output) throws IOException {
        // Отправляем ответ
        String response = "HTTP/1.1 200 OK\r\n" +
                          "Content-Type: text/html\r\n";

        output.write(response.getBytes());
        output.flush();
    }

}
