package org.nauka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class InitWebsiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(InitWebsiteApplication.class, args);
    }

}
