package com.example.find_friend_backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.find_friend_backend.exception.BussniessException;
import com.example.find_friend_backend.pojo.User;
import com.example.find_friend_backend.pojo.request.UserLoginRequest;
import com.example.find_friend_backend.service.UserService;
import com.example.find_friend_backend.mapper.UserMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.example.find_friend_backend.common.ErrorCode.*;
import static com.example.find_friend_backend.common.constant.USER_LOGIN_STATE;

/**
* @author DDD
* @description 针对表【user】的数据库操作Service实现
* @createDate 2025-08-19 17:05:48
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService{
    //登录盐值
    private static final String SALT = "find_friend";

    /**
     * 用户登录，成功返回true,失败返回false
     * @param userLoginRequest
     * @return
     */
    @Override
    public User login(UserLoginRequest userLoginRequest, HttpServletRequest request) {
         //校验参数是否为空
        if (userLoginRequest == null) {
            throw new BussniessException(NULL_ERROR);
        }
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        //校验账号密码为空
        if(StringUtils.isAllBlank(userAccount,userPassword)){
            throw new BussniessException(NULL_ERROR,"账号密码不能为空");
        }

        //校验账号不少于4位
        if(userAccount.length() < 4){
            throw new BussniessException(ACCOUNT_LENGTH_ERROR,"账号不能少于4位");
        }

        //校验密码不少于8位
        if(userPassword.length() < 8){
            throw new BussniessException(PASSWORD_LENGTH_ERROR,"密码不能少于8位");
        }
        //校验账号不能包含特殊字符
        if(!StringUtils.isAlphanumeric(userAccount)){
            throw new BussniessException(ACCOUNT_ERROR,"账号不能包含特殊字符");
        }
        // 对输入的密码进行加密
        String encryptPassword = DigestUtils.md5DigestAsHex((userPassword + SALT).getBytes());
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_account",userAccount);
        queryWrapper.eq("userPassword", encryptPassword);
//        queryWrapper.eq("user_password", userPassword);

        //查询用户是否存在
        User u=this.getOne(queryWrapper);
        if(u==null){
            throw new BussniessException(NULL_ERROR,"账户或密码错误");
        }

        //设置session
        request.getSession().setAttribute(USER_LOGIN_STATE,u);
        //脱敏
        return getSafetyUser(u);
    }


    //用户信息脱敏
    @Override
    public User getSafetyUser(User originUser) {
        User safetyUser = new User();
        safetyUser.setId(originUser.getId());
        safetyUser.setUserName(originUser.getUserName());
        safetyUser.setUserAccount(originUser.getUserAccount());
        safetyUser.setAvatarurl(originUser.getAvatarurl());
        safetyUser.setGender(originUser.getGender());
        safetyUser.setPhone(originUser.getPhone());
        safetyUser.setEmail(originUser.getEmail());
        safetyUser.setUserStatus(originUser.getUserStatus());
        safetyUser.setUserRole(originUser.getUserRole());
        safetyUser.setCreateTime(originUser.getCreateTime());
        return safetyUser;
    }

    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {
        //对帐号，密码，确认密码进行判空校验
        if(!StringUtils.isNoneBlank(userAccount,userPassword,checkPassword)){
            throw new BussniessException(NULL_ERROR,"账号密码不能为空");
        }

        //账号不少于4位
        if(userAccount.length() < 4){
            throw new BussniessException(ACCOUNT_LENGTH_ERROR,"账号不能少于4位");
        }
        //密码不少于8位
        if(userPassword.length() < 8){
            throw new BussniessException(PASSWORD_LENGTH_ERROR,"密码不能少于8位");
        }
        //校验账号不能包含特殊字符
        if(!StringUtils.isAlphanumeric(userAccount)){
            throw new BussniessException(ACCOUNT_ERROR,"账号不能包含特殊字符");
        }
        //校验密码和校验密码是否一致
        if(!userPassword.equals(checkPassword)){
            throw new BussniessException(NO_PASSWORD_ERROR,"密码和校验密码不一致");
        }
        //校验账号是否存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_account",userAccount);
        User u=this.getOne(queryWrapper);
        if(u!=null){
            throw new BussniessException(ACCOUNT_EXIST,"账号已经存在");
        }
        //对密码进行加密
        String encryptPassword = DigestUtils.md5DigestAsHex((userPassword + SALT).getBytes());
        //创建用户
        User user = new User();
        user.setUserAccount(userAccount);
        user.setUserPassword(encryptPassword);
        boolean save = this.save(user);
        if(!save){
            throw new BussniessException(REGISTER_ERROR,"注册失败");
        }
        return user.getId();
    }

    /**
     * 根据标签搜索用户方法1：sql直接查询
     * @param tagsList 标签名，["java","python"]
     * @return 符合条件的用户列表
     */
    @Override
    public List<User> searchUserByTag(List<String> tagsList) {
        if(tagsList == null || tagsList.size() == 0){
            throw new BussniessException(TAG_ERROR,"标签不能为空");
        }
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
       // 使用 like 查询包含所有标签的用户，将标签列表用逗号连接作为查询条件
       //tagsList的存储是["java","python"]
        //error:这样进行匹配有问题，例如查询java，会把javascript都查出来,生成的是WHERE tags LIKE '%java%' AND tags LIKE '%python%'
//        for (String tag :tagsList) {
//            queryWrapper.like("tags", tag);
//
//        }

        //TODO：sql查询
        //正确的方法是使用apply+正则表达式查询
        for (String tag:
             tagsList) {
            queryWrapper.apply("tags REGEXP '\""+tag+"\"' ");
        }

        List<User> collect = this.list(queryWrapper);
        //TODO:本地查询
//        List<User> userList = new ArrayList<>();
//        String tag=tagsList.get(0);
//        queryWrapper.apply("tags like '%"+tag+"%'");
//        userList = this.list(queryWrapper);
//        List<User> collect = userList.stream().filter(user -> {
//            String tags = user.getTags();
//            //将取出来的标签反序列化为set(去重)
//            Set<String> tagSet = new Gson().fromJson(tags, new TypeToken<Set<String>>() {
//            }.getType());
//            //判断是否包含所有标签
//            for (String t :
//                    tagsList) {
//                if (!tagSet.contains(t)) {
//                    return false;
//                }
//            }
//            return true;
//        }).collect(Collectors.toList());
//
//        //TODO:使用or查询
//        for (String tag:
//             tagsList) {
//            queryWrapper.or().apply("tags REGEXP '\""+tag+"\"' ");
//        }
//        List<User> collect = this.list(queryWrapper);
        return collect.stream().map(this::getSafetyUser).collect(Collectors.toList());
    }



}




