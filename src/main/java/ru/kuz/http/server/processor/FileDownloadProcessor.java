package ru.kuz.http.server.processor;

import ru.kuz.http.server.HttpRequest;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;

public class FileDownloadProcessor implements RequestProcessor {

    @Override
    public void execute(HttpRequest request, OutputStream output) throws IOException {
        String requestUri = request.getUri();
        String [] fileName = requestUri.split("download/");
        File file = new File("src/main/resources/static/"+fileName[1]);
        System.out.println("Downloading "+fileName[1]);
        byte[] bytes = Files.readAllBytes(file.toPath());

        String response = "HTTP/1.1 200 OK\r\n" +
                          "Content-Type: application/octet-stream\r\n" +  // для скачивания
                          "Content-Disposition: attachment; filename="+fileName[1]+"\r\n" +
                          "Content-Length: " + bytes.length + "\r\n" +
                          "\r\n";

        output.write(response.getBytes());
        output.write(bytes);
        output.flush();
    }
}