package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdRole 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_role:*）。
 */
@Component
public class IdRoleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_role/page", "base_app_id_role:list");
        m.put("GET /id_role/tree", "base_app_id_role:list");
        m.put("GET /id_role/options", "base_app_id_role:list");
        m.put("GET /id_role/bind-values", "base_app_id_role:list");
        m.put("GET /id_role/{id}", "base_app_id_role:list");
        m.put("GET /id_role/{id}/with-children", "base_app_id_role:list");
        m.put("POST /id_role/export", "base_app_id_role:list");
        m.put("GET /id_role/import-template", "base_app_id_role:list");
        m.put("GET /id_role/import/failed", "base_app_id_role:list");
        m.put("POST /id_role", "base_app_id_role:add");
        m.put("PUT /id_role", "base_app_id_role:edit");
        m.put("POST /id_role/import", "base_app_id_role:add");
        m.put("POST /id_role/save-with-children", "base_app_id_role:edit");
        m.put("DELETE /id_role/{id}", "base_app_id_role:remove");
        return m;
    }
}
