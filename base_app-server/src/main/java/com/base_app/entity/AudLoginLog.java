package com.base_app.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 登录日志
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("aud_login_log")
public class AudLoginLog extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 账号
     */
    private String username;

    /**
     * 登录IP
     */
    private String loginIp;

    /**
     * 登录时间
     */
    private LocalDateTime loginTime;

    /**
     * 登录方式
     */
    private Integer loginType;

    /**
     * 是否成功
     */
    private Integer success;

    /**
     * 失败原因
     */
    private String failReason;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
