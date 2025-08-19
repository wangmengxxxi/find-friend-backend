package com.example.find_friend_backend.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName user
 */
@TableName(value ="user")
@Data
public class User implements Serializable {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户账户
     */
    private String userAccount;

    /**
     * 用户密码
     */
    private String userPassword;

    /**
     * 头像的路径
     */
    private String avatarurl;

    /**
     * 性别：0为男性，1为女性
     */
    private Integer gender;

    /**
     * 电话号码
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 用户权限：默认为0，0-普通用户，1-管理员
     */
    private Integer userRole;

    /**
     * 用户状态，默认0
     */
    private Integer userStatus;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间，默认当前
     */
    private Date updateTime;


    /**
     * 是否删除，默认0，逻辑删除
     */
    @TableLogic
    private Integer isdelete;

    /**
     * 用户标签，支持JSON字符串或逗号分隔的标签
     */
    private String tags;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}