package com.example.find_friend_backend.service.impl;

import com.example.find_friend_backend.pojo.User;
import com.example.find_friend_backend.pojo.request.UserLoginRequest;
import com.example.find_friend_backend.service.UserService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@ExtendWith(SpringExtension.class)
class UserServiceImplTest {
    @Resource
    private UserService userService;

    @Test
    void userRegister() {
        String userAccount = "testRegister";
//        String userAccount = "test";
        String userPassword = "12345678";
        String checkPassword = "12345678";
        long l = userService.userRegister(userAccount, userPassword, checkPassword);
        System.out.println(l);
    }

//    @Test
//    void login() {
//        //不进行md5密码加密的登录测试
//        UserLoginRequest user = new UserLoginRequest();
//        user.setUserAccount("logintest");
//        user.setUserPassword("12345678");
//        User u=userService.login(user,request);
//        if (u != null){
//            System.out.println("登录成功");
//        }
//        else{
//            System.out.println("登录失败");
//        }
//    }
}