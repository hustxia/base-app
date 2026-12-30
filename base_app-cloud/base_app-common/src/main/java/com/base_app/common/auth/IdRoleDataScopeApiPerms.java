package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdRoleDataScope 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_role_data_scope:*）。
 */
@Component
public class IdRoleDataScopeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_role_data_scope/page", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/tree", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/options", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/bind-values", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/{id}", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/{id}/with-children", "base_app_id_role_data_scope:list");
        m.put("POST /id_role_data_scope/export", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/import-template", "base_app_id_role_data_scope:list");
        m.put("GET /id_role_data_scope/import/failed", "base_app_id_role_data_scope:list");
        m.put("POST /id_role_data_scope", "base_app_id_role_data_scope:add");
        m.put("PUT /id_role_data_scope", "base_app_id_role_data_scope:edit");
        m.put("POST /id_role_data_scope/import", "base_app_id_role_data_scope:add");
        m.put("POST /id_role_data_scope/save-with-children", "base_app_id_role_data_scope:edit");
        m.put("DELETE /id_role_data_scope/{id}", "base_app_id_role_data_scope:remove");
        return m;
    }
}
