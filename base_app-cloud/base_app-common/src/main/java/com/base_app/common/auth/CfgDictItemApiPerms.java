package com.base_app.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CfgDictItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（base_app_cfg_dict_item:*）。
 */
@Component
public class CfgDictItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /cfg_dict_item/page", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/tree", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/options", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/bind-values", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/{id}", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/{id}/with-children", "base_app_cfg_dict_item:list");
        m.put("POST /cfg_dict_item/export", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/import-template", "base_app_cfg_dict_item:list");
        m.put("GET /cfg_dict_item/import/failed", "base_app_cfg_dict_item:list");
        m.put("POST /cfg_dict_item", "base_app_cfg_dict_item:add");
        m.put("PUT /cfg_dict_item", "base_app_cfg_dict_item:edit");
        m.put("POST /cfg_dict_item/import", "base_app_cfg_dict_item:add");
        m.put("POST /cfg_dict_item/save-with-children", "base_app_cfg_dict_item:edit");
        m.put("DELETE /cfg_dict_item/{id}", "base_app_cfg_dict_item:remove");
        return m;
    }
}
