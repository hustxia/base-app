package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdSession 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_session:*）。
 */
@Component
public class IdSessionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_session/page", "base_app_id_session:list");
        m.put("GET /id_session/tree", "base_app_id_session:list");
        m.put("GET /id_session/options", "base_app_id_session:list");
        m.put("GET /id_session/bind-values", "base_app_id_session:list");
        m.put("GET /id_session/{id}", "base_app_id_session:list");
        m.put("GET /id_session/{id}/with-children", "base_app_id_session:list");
        m.put("POST /id_session/export", "base_app_id_session:list");
        m.put("GET /id_session/import-template", "base_app_id_session:list");
        m.put("GET /id_session/import/failed", "base_app_id_session:list");
        m.put("POST /id_session", "base_app_id_session:add");
        m.put("PUT /id_session", "base_app_id_session:edit");
        m.put("POST /id_session/import", "base_app_id_session:add");
        m.put("POST /id_session/save-with-children", "base_app_id_session:edit");
        m.put("DELETE /id_session/{id}", "base_app_id_session:remove");
        return m;
    }
}
