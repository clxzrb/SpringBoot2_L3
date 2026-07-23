package com.edu.seiryo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.edu.seiryo.mapper")
public class SpringBoot2L3Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringBoot2L3Application.class, args);
    }

}
