package com.example.find_friend_backend.service;

import com.example.find_friend_backend.pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.find_friend_backend.pojo.request.UserLoginRequest;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

/**
* @author DDD
* @description 针对表【user】的数据库操作Service
* @createDate 2025-08-19 17:05:48
*/
public interface UserService extends IService<User> {

    /**
     * 用户登录，成功后返回脱敏后的用户信息
     * @param userLoginRequest
     *  @param request
     * @return
     */
    public User login(UserLoginRequest userLoginRequest, HttpServletRequest request);

    /**
     *
     * 用户信息加密
     */
    public User getSafetyUser(User originUser);

    /**
     *
     * 用户注册
     * @param userAccount
     * @param userPassword
     * @param checkPassword
     * @return 新用户id
     */
    public long userRegister(String userAccount, String userPassword, String checkPassword);


    /**
     * 根据标签搜索用户
     * @param tagsList 标签名["java","python"]
     * @return 符合条件的用户列表
     */
    public List<User> searchUserByTag(List<String> tagsList);
}
