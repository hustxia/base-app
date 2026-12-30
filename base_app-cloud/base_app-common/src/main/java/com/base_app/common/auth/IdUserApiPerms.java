package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdUser 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_user:*）。
 */
@Component
public class IdUserApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_user/page", "base_app_id_user:list");
        m.put("GET /id_user/tree", "base_app_id_user:list");
        m.put("GET /id_user/options", "base_app_id_user:list");
        m.put("GET /id_user/bind-values", "base_app_id_user:list");
        m.put("GET /id_user/{id}", "base_app_id_user:list");
        m.put("GET /id_user/{id}/with-children", "base_app_id_user:list");
        m.put("POST /id_user/export", "base_app_id_user:list");
        m.put("GET /id_user/import-template", "base_app_id_user:list");
        m.put("GET /id_user/import/failed", "base_app_id_user:list");
        m.put("POST /id_user", "base_app_id_user:add");
        m.put("PUT /id_user", "base_app_id_user:edit");
        m.put("POST /id_user/import", "base_app_id_user:add");
        m.put("POST /id_user/save-with-children", "base_app_id_user:edit");
        m.put("DELETE /id_user/{id}", "base_app_id_user:remove");
        return m;
    }
}
