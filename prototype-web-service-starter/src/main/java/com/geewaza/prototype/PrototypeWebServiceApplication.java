package com.geewaza.prototype;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@Slf4j
@SpringBootApplication
public class PrototypeWebServiceApplication {

    private static final String SERVER_SSL_KEY_STORE = "server.ssl.key-store";

    public static void main(String[] args) {
        Environment env = SpringApplication.run(PrototypeWebServiceApplication.class, args)
            .getEnvironment();

        String protocol = "http";
        if (env.getProperty(SERVER_SSL_KEY_STORE) != null) {
            protocol = "https";
        }

        log.info("\n"
                + "================================================================\n\t" +
                "Application '{}' is running! Access URLs:\n\t" +
                "Local: \t{}://localhost:{}/doc.html?language=zh_CN&lang=cn#/home\n\t" +
                "Profile(s): \t{}\n"
                + "================================================================",
            env.getProperty("spring.application.name"),
            protocol,
            env.getProperty("server.port"),
            env.getActiveProfiles());

    }

}
