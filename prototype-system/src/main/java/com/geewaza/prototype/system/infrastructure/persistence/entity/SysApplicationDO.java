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
 * 应用表
 * </p>
 *
 * @author mybatis-plus generator
 * @since 2025-05-01 03:12:41
 */
@Getter
@Setter
@TableName("sys_application")
public class SysApplicationDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 应用负责人用户主键id
     */
    private Long ownerId;

    /**
     * 应用名称
     */
    private String name;

    /**
     * 应用唯一code
     */
    private String code;

    /**
     * 应用类型(1-主应用，2-二方应用，3-三方应用)
     */
    private Integer type;

    /**
     * 状态（0-待发布,1-已发布）
     */
    private Integer status;

    /**
     * 认证中心认证成功后允许的回调地址
     */
    private String callBackUrl;

    /**
     * 描述
     */
    private String description;

    /**
     * 首页跳转地址
     */
    private String indexUrl;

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
