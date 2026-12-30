package com.base_app.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.base_app.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 权限项
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("id_permission")
public class IdPermission extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 权限名称
     */
    private String permName;

    /**
     * 权限标识
     */
    private String permCode;

    /**
     * 类型 1菜单 2按钮 3接口
     */
    private Integer permType;

    /**
     * 路由或接口路径
     */
    private String path;

    /**
     * 上级权限ID
     */
    private Long parentId;

    /**
     * 排序
     */
    private Integer sortNo;

    /**
     * 是否显示
     */
    private Integer visible;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}
