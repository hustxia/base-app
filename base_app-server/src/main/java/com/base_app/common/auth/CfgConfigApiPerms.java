package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CfgConfig 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_cfg_config:*）。
 */
@Component
public class CfgConfigApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cfg_config/page", "base_app_cfg_config:list");
        m.put("GET /cfg_config/tree", "base_app_cfg_config:list");
        m.put("GET /cfg_config/options", "base_app_cfg_config:list");
        m.put("GET /cfg_config/bind-values", "base_app_cfg_config:list");
        m.put("GET /cfg_config/{id}", "base_app_cfg_config:list");
        m.put("GET /cfg_config/{id}/with-children", "base_app_cfg_config:list");
        m.put("POST /cfg_config/export", "base_app_cfg_config:list");
        m.put("GET /cfg_config/import-template", "base_app_cfg_config:list");
        m.put("GET /cfg_config/import/failed", "base_app_cfg_config:list");
        m.put("POST /cfg_config", "base_app_cfg_config:add");
        m.put("PUT /cfg_config", "base_app_cfg_config:edit");
        m.put("POST /cfg_config/import", "base_app_cfg_config:add");
        m.put("POST /cfg_config/save-with-children", "base_app_cfg_config:edit");
        m.put("DELETE /cfg_config/{id}", "base_app_cfg_config:remove");
        return m;
    }
}
