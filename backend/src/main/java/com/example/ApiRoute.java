package com.example;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.stereotype.Component;

@Component
public class ApiRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        
        restConfiguration()
            .component("servlet")
            .bindingMode(RestBindingMode.json)
            .dataFormatProperty("prettyPrint", "true")
            .enableCORS(true)
            .corsHeaderProperty("Access-Control-Allow-Origin", "*")
            .corsHeaderProperty("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
            .corsHeaderProperty("Access-Control-Allow-Headers", "Origin, X-Requested-With, Content-Type, Accept, Authorization");

        rest("/hello")
            .get()
            .to("direct:hello");

        from("direct:hello")
            .setBody(constant("{\"message\": \"Hello from Apache Camel!\", \"timestamp\": \"" + System.currentTimeMillis() + "\"}"))
            .setHeader("Content-Type", constant("application/json"));
    }
}
