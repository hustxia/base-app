package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AudScheduledTask 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_aud_scheduled_task:*）。
 */
@Component
public class AudScheduledTaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /aud_scheduled_task/page", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/tree", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/options", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/bind-values", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/{id}", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/{id}/with-children", "base_app_aud_scheduled_task:list");
        m.put("POST /aud_scheduled_task/export", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/import-template", "base_app_aud_scheduled_task:list");
        m.put("GET /aud_scheduled_task/import/failed", "base_app_aud_scheduled_task:list");
        m.put("POST /aud_scheduled_task", "base_app_aud_scheduled_task:add");
        m.put("PUT /aud_scheduled_task", "base_app_aud_scheduled_task:edit");
        m.put("POST /aud_scheduled_task/import", "base_app_aud_scheduled_task:add");
        m.put("POST /aud_scheduled_task/save-with-children", "base_app_aud_scheduled_task:edit");
        m.put("DELETE /aud_scheduled_task/{id}", "base_app_aud_scheduled_task:remove");
        return m;
    }
}
