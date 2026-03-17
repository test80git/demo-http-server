package ru.kuz.http.server;

import ru.kuz.http.server.enums.HttpMethod;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private String rawRequest;
    private HttpMethod method;
    private String uri;
    private String query;

    public Map<String, String> getParameters() {
        return parameters;
    }

    private Map<String, String> parameters;

    public HttpRequest(String rawRequest) {
        this.rawRequest = rawRequest;
        this.parse();
    }

    // GET / HTTP/1.1
    public String parse() {
        this.parameters = new HashMap<>();
        int startIndex = rawRequest.indexOf(' ');
        int endIndex = rawRequest.indexOf(' ', startIndex + 1);
        method = HttpMethod.valueOf(rawRequest.substring(0, startIndex));
        uri = rawRequest.substring(startIndex + 1, endIndex);
        query = rawRequest.substring(endIndex + 1);
        if (uri.contains("?")) {
            uri = parseParameters(uri);
        }
        return uri + "?" + query;
    }

    private String parseParameters(String uri) {
        String[] params = uri.split("\\?", 2);

        String[] param = params[1].split("&");
        for (String keyValue : param) {
            String[] kv = keyValue.split("=");
            parameters.put(kv[0], kv[1]);
        }
        return params[0];
    }


    public void print(boolean showRawRequest) {
        if (showRawRequest) {
            System.out.println(rawRequest);
        }
        System.out.println("Method: " + method);
        System.out.println("URI: " + uri);
        System.out.println("Parameters: " + parameters);
        System.out.println("Query: " + query);
    }

    public String getUri() {
        return uri;
    }

    public String getQuery() {
        return query;
    }
}
