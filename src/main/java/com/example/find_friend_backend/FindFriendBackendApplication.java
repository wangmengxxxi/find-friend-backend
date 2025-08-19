package com.example.find_friend_backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.find_friend_backend.mapper")
public class FindFriendBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FindFriendBackendApplication.class, args);
    }

}
