package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdUserPosition 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_user_position:*）。
 */
@Component
public class IdUserPositionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_user_position/page", "base_app_id_user_position:list");
        m.put("GET /id_user_position/tree", "base_app_id_user_position:list");
        m.put("GET /id_user_position/options", "base_app_id_user_position:list");
        m.put("GET /id_user_position/bind-values", "base_app_id_user_position:list");
        m.put("GET /id_user_position/{id}", "base_app_id_user_position:list");
        m.put("GET /id_user_position/{id}/with-children", "base_app_id_user_position:list");
        m.put("POST /id_user_position/export", "base_app_id_user_position:list");
        m.put("GET /id_user_position/import-template", "base_app_id_user_position:list");
        m.put("GET /id_user_position/import/failed", "base_app_id_user_position:list");
        m.put("POST /id_user_position", "base_app_id_user_position:add");
        m.put("PUT /id_user_position", "base_app_id_user_position:edit");
        m.put("POST /id_user_position/import", "base_app_id_user_position:add");
        m.put("POST /id_user_position/save-with-children", "base_app_id_user_position:edit");
        m.put("DELETE /id_user_position/{id}", "base_app_id_user_position:remove");
        return m;
    }
}
