package com.base_app.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户主表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_user")
public class IdUser extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 登录账号
     */
    private String username;

    /**
     * 姓名
     */
    private String realName;

    /**
     * 密码哈希
     */
    private String passwordHash;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 状态 1启用 0停用
     */
    private Integer status;

    /**
     * 最后登录时间
     */
    private LocalDateTime lastLoginTime;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
