package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdRolePermission 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_role_permission:*）。
 */
@Component
public class IdRolePermissionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_role_permission/page", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/tree", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/options", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/bind-values", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/{id}", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/{id}/with-children", "base_app_id_role_permission:list");
        m.put("POST /id_role_permission/export", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/import-template", "base_app_id_role_permission:list");
        m.put("GET /id_role_permission/import/failed", "base_app_id_role_permission:list");
        m.put("POST /id_role_permission", "base_app_id_role_permission:add");
        m.put("PUT /id_role_permission", "base_app_id_role_permission:edit");
        m.put("POST /id_role_permission/import", "base_app_id_role_permission:add");
        m.put("POST /id_role_permission/save-with-children", "base_app_id_role_permission:edit");
        m.put("DELETE /id_role_permission/{id}", "base_app_id_role_permission:remove");
        return m;
    }
}
