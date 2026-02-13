package com.yun.springboot2project.domain;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;

/**
* 用户表
*/
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("user")
@ApiModel(value = "User对象", description = "用户表")
public class User implements Serializable {

private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty(value = "主键ID")
    @TableField("id")
    private Integer id;
    
    /**
    * 用户名
    */
    @ApiModelProperty(value = "用户名")
    @TableField("username")
    private String username;
    
    /**
    * 密码
    */
    @ApiModelProperty(value = "密码")
    @TableField("password")
    private String password;
    
    /**
    * 邮箱
    */
    @ApiModelProperty(value = "邮箱")
    @TableField("email")
    private String email;
    
    /**
    * 创建时间
    */
    @ApiModelProperty(value = "创建时间")
    @TableField("created_at")
    private Date createdAt;
    
}