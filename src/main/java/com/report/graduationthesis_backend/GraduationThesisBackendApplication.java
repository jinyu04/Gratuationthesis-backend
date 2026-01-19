package com.report.graduationthesis_backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.report.graduationthesis_backend.mapper")
@SpringBootApplication
public class GraduationThesisBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(GraduationThesisBackendApplication.class, args);
    }

}
