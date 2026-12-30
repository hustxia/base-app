package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdUserProfile 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_user_profile:*）。
 */
@Component
public class IdUserProfileApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_user_profile/page", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/tree", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/options", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/bind-values", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/{id}", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/{id}/with-children", "base_app_id_user_profile:list");
        m.put("POST /id_user_profile/export", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/import-template", "base_app_id_user_profile:list");
        m.put("GET /id_user_profile/import/failed", "base_app_id_user_profile:list");
        m.put("POST /id_user_profile", "base_app_id_user_profile:add");
        m.put("PUT /id_user_profile", "base_app_id_user_profile:edit");
        m.put("POST /id_user_profile/import", "base_app_id_user_profile:add");
        m.put("POST /id_user_profile/save-with-children", "base_app_id_user_profile:edit");
        m.put("DELETE /id_user_profile/{id}", "base_app_id_user_profile:remove");
        return m;
    }
}
