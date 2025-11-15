package com.geewaza.prototype.system.infrastructure.persistence.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author mybatis-plus generator
 * @since 2025-05-01 03:12:41
 */
@Getter
@Setter
@TableName("sys_user")
public class SysUserDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户名（唯一）
     */
    private String username;

    /**
     * 用户密码
     */
    private String password;

    /**
     * 性别
     */
    private Integer gender;

    /**
     * 昵称
     */
    private String nikeName;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 姓名全拼
     */
    private String nameSpell;

    /**
     * 姓名简拼
     */
    private String nameShortSpell;

    /**
     * 是否为默认密码（0-否，1-是）
     */
    private Boolean isDefaultPwd;

    /**
     * 最近一次登录时间
     */
    private LocalDateTime lastLoginTime;

    /**
     * 最近一次修改密码时间
     */
    private LocalDateTime pwdLastSetTime;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 手机号是否验证（0-否，1-是）
     */
    private Boolean mobileVerified;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 邮箱是否验证（0-否，1-是）
     */
    private Boolean emailVerified;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 数据状态(0-默认,1-删除)
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 创建者
     */
    @TableField(fill = FieldFill.INSERT)
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新者
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
