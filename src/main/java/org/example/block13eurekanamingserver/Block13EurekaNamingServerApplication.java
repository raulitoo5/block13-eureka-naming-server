package org.example.block13eurekanamingserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class Block13EurekaNamingServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Block13EurekaNamingServerApplication.class, args);
    }

}
