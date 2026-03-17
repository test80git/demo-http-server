package ru.kuz.http.server.dispatcher;

import ru.kuz.http.server.HttpRequest;
import ru.kuz.http.server.processor.CalculatorRequestProcessor;
import ru.kuz.http.server.processor.FaviconRequestProcessor;
import ru.kuz.http.server.processor.HelloRequestProcessor;
import ru.kuz.http.server.processor.NotFoundRequestProcessor;
import ru.kuz.http.server.processor.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;

public class Dispatcher {

    private RequestProcessor helloProcessor;
    private RequestProcessor calculateProcessor;
    private RequestProcessor notFoundProcessor;
    private RequestProcessor faviconProcessor;

    public Dispatcher() {
        this.helloProcessor = new HelloRequestProcessor();
        this.calculateProcessor = new CalculatorRequestProcessor();
        this.notFoundProcessor = new NotFoundRequestProcessor();
        this.faviconProcessor = new FaviconRequestProcessor();
    }

    public  void execute(final HttpRequest request, final OutputStream output) throws IOException {
        if (request.getUri().equals("/hello")) {
            helloProcessor.execute(request, output);
        } else if (request.getUri().equals("/calculator")) {
            calculateProcessor.execute(request,output);
        } else if (request.getUri().equals("/favicon.ico")) {
            faviconProcessor.execute(request, output);
        } else {
            notFoundProcessor.execute(request,output);
        }
    }
}
