package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * IdUserOrg 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_id_user_org:*）。
 */
@Component
public class IdUserOrgApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /id_user_org/page", "base_app_id_user_org:list");
        m.put("GET /id_user_org/tree", "base_app_id_user_org:list");
        m.put("GET /id_user_org/options", "base_app_id_user_org:list");
        m.put("GET /id_user_org/bind-values", "base_app_id_user_org:list");
        m.put("GET /id_user_org/{id}", "base_app_id_user_org:list");
        m.put("GET /id_user_org/{id}/with-children", "base_app_id_user_org:list");
        m.put("POST /id_user_org/export", "base_app_id_user_org:list");
        m.put("GET /id_user_org/import-template", "base_app_id_user_org:list");
        m.put("GET /id_user_org/import/failed", "base_app_id_user_org:list");
        m.put("POST /id_user_org", "base_app_id_user_org:add");
        m.put("PUT /id_user_org", "base_app_id_user_org:edit");
        m.put("POST /id_user_org/import", "base_app_id_user_org:add");
        m.put("POST /id_user_org/save-with-children", "base_app_id_user_org:edit");
        m.put("DELETE /id_user_org/{id}", "base_app_id_user_org:remove");
        return m;
    }
}
