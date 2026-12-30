package com.base_app.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 在线会话（令牌落库）
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_session")
public class IdSession extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 访问令牌
     */
    private String token;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 账号
     */
    private String username;

    /**
     * 用户类型
     */
    private String userType;

    /**
     * 过期时间
     */
    private LocalDateTime expireAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
