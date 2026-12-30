package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AudExceptionLog 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_aud_exception_log:*）。
 */
@Component
public class AudExceptionLogApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /aud_exception_log/page", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/tree", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/options", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/bind-values", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/{id}", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/{id}/with-children", "base_app_aud_exception_log:list");
        m.put("POST /aud_exception_log/export", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/import-template", "base_app_aud_exception_log:list");
        m.put("GET /aud_exception_log/import/failed", "base_app_aud_exception_log:list");
        m.put("POST /aud_exception_log", "base_app_aud_exception_log:add");
        m.put("PUT /aud_exception_log", "base_app_aud_exception_log:edit");
        m.put("POST /aud_exception_log/import", "base_app_aud_exception_log:add");
        m.put("POST /aud_exception_log/save-with-children", "base_app_aud_exception_log:edit");
        m.put("DELETE /aud_exception_log/{id}", "base_app_aud_exception_log:remove");
        return m;
    }
}
