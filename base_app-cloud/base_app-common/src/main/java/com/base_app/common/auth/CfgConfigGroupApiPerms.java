package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CfgConfigGroup 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_cfg_config_group:*）。
 */
@Component
public class CfgConfigGroupApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cfg_config_group/page", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/tree", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/options", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/bind-values", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/{id}", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/{id}/with-children", "base_app_cfg_config_group:list");
        m.put("POST /cfg_config_group/export", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/import-template", "base_app_cfg_config_group:list");
        m.put("GET /cfg_config_group/import/failed", "base_app_cfg_config_group:list");
        m.put("POST /cfg_config_group", "base_app_cfg_config_group:add");
        m.put("PUT /cfg_config_group", "base_app_cfg_config_group:edit");
        m.put("POST /cfg_config_group/import", "base_app_cfg_config_group:add");
        m.put("POST /cfg_config_group/save-with-children", "base_app_cfg_config_group:edit");
        m.put("DELETE /cfg_config_group/{id}", "base_app_cfg_config_group:remove");
        return m;
    }
}
