package ru.kuz.http.server.dispatcher;

import ru.kuz.http.server.HttpRequest;
import ru.kuz.http.server.processor.CalculatorRequestProcessor;
import ru.kuz.http.server.processor.FaviconRequestProcessor;
import ru.kuz.http.server.processor.HelloRequestProcessor;
import ru.kuz.http.server.processor.NotFoundRequestProcessor;
import ru.kuz.http.server.processor.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class Dispatcher {

    private RequestProcessor notFoundProcessor;
    private Map<String, RequestProcessor> processors;

    public Dispatcher() {
        this.notFoundProcessor = new NotFoundRequestProcessor();
        this.processors = new HashMap<>();
        this.processors.put("/calculator", new CalculatorRequestProcessor());
        this.processors.put("/hello", new HelloRequestProcessor());
        this.processors.put("/favicon", new FaviconRequestProcessor());

    }

    public void execute(final HttpRequest request, final OutputStream output) throws IOException {
       if(!processors.containsKey(request.getUri())){
           notFoundProcessor.execute(request, output);
           return;
       }
       processors.get(request.getUri()).execute(request, output);
    }
}
