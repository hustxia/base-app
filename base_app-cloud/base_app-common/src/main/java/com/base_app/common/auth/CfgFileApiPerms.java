package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CfgFile 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_cfg_file:*）。
 */
@Component
public class CfgFileApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cfg_file/page", "base_app_cfg_file:list");
        m.put("GET /cfg_file/tree", "base_app_cfg_file:list");
        m.put("GET /cfg_file/options", "base_app_cfg_file:list");
        m.put("GET /cfg_file/bind-values", "base_app_cfg_file:list");
        m.put("GET /cfg_file/{id}", "base_app_cfg_file:list");
        m.put("GET /cfg_file/{id}/with-children", "base_app_cfg_file:list");
        m.put("POST /cfg_file/export", "base_app_cfg_file:list");
        m.put("GET /cfg_file/import-template", "base_app_cfg_file:list");
        m.put("GET /cfg_file/import/failed", "base_app_cfg_file:list");
        m.put("POST /cfg_file", "base_app_cfg_file:add");
        m.put("PUT /cfg_file", "base_app_cfg_file:edit");
        m.put("POST /cfg_file/import", "base_app_cfg_file:add");
        m.put("POST /cfg_file/save-with-children", "base_app_cfg_file:edit");
        m.put("DELETE /cfg_file/{id}", "base_app_cfg_file:remove");
        return m;
    }
}
