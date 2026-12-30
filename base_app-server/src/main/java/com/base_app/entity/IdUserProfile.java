package com.base_app.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户扩展信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_user_profile")
public class IdUserProfile extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 工号
     */
    private String employeeNo;

    /**
     * 头像地址
     */
    private String avatar;

    /**
     * 入职日期
     */
    private LocalDate hireDate;

    /**
     * 出生日期
     */
    private LocalDate birthday;

    /**
     * 联系地址
     */
    private String address;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
