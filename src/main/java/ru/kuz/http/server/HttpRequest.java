package ru.kuz.http.server;

import ru.kuz.http.server.enums.HttpMethod;

public class HttpRequest {
    private String rawRequest;
    private HttpMethod method;
    private String uri;
    private String query;

    public HttpRequest(String rawRequest) {
        this.rawRequest = rawRequest;
        this.parse();
    }

    // GET / HTTP/1.1
    public String parse() {
        int startIndex = rawRequest.indexOf(' ');
        int endIndex = rawRequest.indexOf(' ', startIndex + 1);
        method = HttpMethod.valueOf(rawRequest.substring(0, startIndex));
        uri = rawRequest.substring(startIndex + 1, endIndex);
        query = rawRequest.substring(endIndex + 1);
        return uri + "?" + query;
    }


    public void print(boolean showRawRequest) {
        if (showRawRequest) {
            System.out.println(rawRequest);
        }
        System.out.println("Method: " + method);
        System.out.println("URI: " + uri);
        System.out.println("Query: " + query);
    }

    public String getUri() {
        return uri;
    }

    public String getQuery() {
        return query;
    }
}
