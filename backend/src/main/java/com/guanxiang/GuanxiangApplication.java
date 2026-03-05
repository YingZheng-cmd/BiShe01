package com.guanxiang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.guanxiang.mapper")
@SpringBootApplication
public class GuanxiangApplication {
    public static void main(String[] args) {
        SpringApplication.run(GuanxiangApplication.class, args);
    }
}
