package org.example.sringboot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.sringboot.mapper")
public class SringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(SringBootApplication.class, args);
    }

}
