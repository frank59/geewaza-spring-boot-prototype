package com.geewaza.prototype.system.infrastructure.persistence.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 图标表
 * </p>
 *
 * @author mybatis-plus generator
 * @since 2025-05-01 03:12:41
 */
@Getter
@Setter
@TableName("sys_icon")
public class SysIconDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联类型（1-用户头像，2-应用图标，3-租户Logo）
     */
    private Integer type;

    /**
     * 用户或应用主键id
     */
    private Long domainId;

    /**
     * base64图标数据，最大64kb
     */
    private String base64Img;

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
}
