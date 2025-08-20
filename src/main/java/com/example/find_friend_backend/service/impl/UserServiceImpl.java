package com.example.find_friend_backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.find_friend_backend.exception.BussniessException;
import com.example.find_friend_backend.pojo.User;
import com.example.find_friend_backend.pojo.request.UserLoginRequest;
import com.example.find_friend_backend.service.UserService;
import com.example.find_friend_backend.mapper.UserMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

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
}




