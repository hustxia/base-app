package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 异常日志
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("aud_exception_log")
public class AudExceptionLog extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 请求地址
     */
    private String requestUrl;

    /**
     * 异常类型
     */
    private String exceptionType;

    /**
     * 异常信息
     */
    private String exceptionMsg;

    /**
     * 堆栈
     */
    private String stackTrace;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
