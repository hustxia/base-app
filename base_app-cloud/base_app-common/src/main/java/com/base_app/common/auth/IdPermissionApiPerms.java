package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdPermission 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_permission:*）。
 */
@Component
public class IdPermissionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_permission/page", "base_app_id_permission:list");
        m.put("GET /id_permission/tree", "base_app_id_permission:list");
        m.put("GET /id_permission/options", "base_app_id_permission:list");
        m.put("GET /id_permission/bind-values", "base_app_id_permission:list");
        m.put("GET /id_permission/{id}", "base_app_id_permission:list");
        m.put("GET /id_permission/{id}/with-children", "base_app_id_permission:list");
        m.put("POST /id_permission/export", "base_app_id_permission:list");
        m.put("GET /id_permission/import-template", "base_app_id_permission:list");
        m.put("GET /id_permission/import/failed", "base_app_id_permission:list");
        m.put("POST /id_permission", "base_app_id_permission:add");
        m.put("PUT /id_permission", "base_app_id_permission:edit");
        m.put("POST /id_permission/import", "base_app_id_permission:add");
        m.put("POST /id_permission/save-with-children", "base_app_id_permission:edit");
        m.put("DELETE /id_permission/{id}", "base_app_id_permission:remove");
        return m;
    }
}
