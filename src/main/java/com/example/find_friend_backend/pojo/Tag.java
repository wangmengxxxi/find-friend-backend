package com.example.find_friend_backend.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName tag
 */
@TableName(value ="tag")
@Data
public class Tag implements Serializable {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 标签名，必须唯一
     */
    private String tagname;

    /**
     * 上传标签的用户ID
     */
    private Integer userid;

    /**
     * 父标签ID，用于分类
     */
    private Integer parentid;

    /**
     * 是否为父标签：0=否，1=是
     */
    private Integer isparent;

    /**
     * 创建时间
     */
    private Date createtime;

    /**
     * 更新时间
     */
    private Date updatetime;

    /**
     * 是否删除：0=否，1=是
     */
    @TableLogic
    private Integer isdelete;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}