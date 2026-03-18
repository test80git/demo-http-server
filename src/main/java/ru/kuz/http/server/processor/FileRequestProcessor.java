package ru.kuz.http.server.processor;

import ru.kuz.http.server.HttpRequest;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileRequestProcessor implements RequestProcessor {

    @Override
    public void execute(HttpRequest request, OutputStream output) throws IOException {
        String filePath = "src/main/resources/static/" + request.getUri().substring(1);
        File file = new File(filePath);

        if (!file.exists()) {
            // 404 Not Found
            return;
        }

        String mimeType = getMimeType(file.getName());
        byte[] bytes = Files.readAllBytes(file.toPath());

        String response = "HTTP/1.1 200 OK\r\n" +
                          "Content-Type: " + mimeType + "\r\n" +
                          "Content-Length: " + bytes.length + "\r\n" +
                          "\r\n";

        output.write(response.getBytes());
        output.write(bytes);
        output.flush();
    }

    private String getMimeType(String filename) {
        if (filename.endsWith(".txt")) return "text/txt";
        if (filename.endsWith(".ico")) return "image/x-icon";
        if (filename.endsWith(".jpg") || filename.endsWith(".jpeg")) return "image/jpeg";
        if (filename.endsWith(".png")) return "image/png";
        if (filename.endsWith(".gif")) return "image/gif";
        if (filename.endsWith(".pdf")) return "application/pdf";
        return "application/octet-stream";  // для всех остальных
    }

}
