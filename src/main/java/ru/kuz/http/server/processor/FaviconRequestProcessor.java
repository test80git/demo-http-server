package ru.kuz.http.server.processor;

import ru.kuz.http.server.HttpRequest;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FaviconRequestProcessor implements RequestProcessor {
    @Override
    public void execute(HttpRequest request, OutputStream output) throws IOException {
        // Отправляем ответ
        File file = new File("src/main/resources/static/favicon.ico");
        byte[] bytes = Files.readAllBytes(Paths.get("src/main/resources/static/", file.getName()));

        String response = "HTTP/1.1 200 OK\r\n" +
                          "Content-Type: image/vnd.microsoft.icon\r\n" +
                          "Content-Length: " + bytes.length + "\r\n" +
                          "\r\n";

        output.write(response.getBytes());
        output.write(bytes);
        output.flush();
    }

}
