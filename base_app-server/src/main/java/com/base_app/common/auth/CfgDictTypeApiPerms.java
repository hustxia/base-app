package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CfgDictType 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_cfg_dict_type:*）。
 */
@Component
public class CfgDictTypeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cfg_dict_type/page", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/tree", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/options", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/bind-values", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/{id}", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/{id}/with-children", "base_app_cfg_dict_type:list");
        m.put("POST /cfg_dict_type/export", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/import-template", "base_app_cfg_dict_type:list");
        m.put("GET /cfg_dict_type/import/failed", "base_app_cfg_dict_type:list");
        m.put("POST /cfg_dict_type", "base_app_cfg_dict_type:add");
        m.put("PUT /cfg_dict_type", "base_app_cfg_dict_type:edit");
        m.put("POST /cfg_dict_type/import", "base_app_cfg_dict_type:add");
        m.put("POST /cfg_dict_type/save-with-children", "base_app_cfg_dict_type:edit");
        m.put("DELETE /cfg_dict_type/{id}", "base_app_cfg_dict_type:remove");
        return m;
    }
}
