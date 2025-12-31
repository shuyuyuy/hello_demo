package com.example.hello_demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloDemoApplication implements ApplicationRunner {

    @Value("${server.port:8080}")
    private String port;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    public static void main(String[] args) {
        SpringApplication.run(HelloDemoApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String helloUrl = String.format("http://localhost:%s%s/hello", port, contextPath);
        System.out.println("\n=== Hello World API Available At: " + helloUrl + " ===\n");
    }

}