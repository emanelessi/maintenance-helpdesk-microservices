
package com.helpdesk.helpdesksystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class HelpdeskSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(HelpdeskSystemApplication.class, args);
    }
}
