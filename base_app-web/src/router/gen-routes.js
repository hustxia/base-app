/* eslint-disable */
// 该文件由代码生成器自动维护，请勿手工编辑。
// 注册/删除菜单后会自动重建；要移除某个生成页面，请先删除表配置。
// 结构为三级：系统 → 业务域 → 页面，菜单树与路由共用同一套分组推导。
import Layout from '@/layout/index.vue'
import { h } from 'vue'
import { RouterView } from 'vue-router'
const GroupView = { name: 'GroupView', render: () => h(RouterView) }

export default [
  {
    path: '/base_app',
    component: Layout,
    meta: { title: '基础应用系统', i18nKey: 'menu.base_app' },
    children: [
      {
        path: 'system',
        component: GroupView,
        meta: { title: '系统管理', i18nKey: 'menu.base_app.system' },
        children: [
          {
            path: 'id_user/list',
            name: 'IdUser',
            component: () => import('@/views/id_user/index.vue'),
            meta: { title: '用户主表', i18nKey: 'menu.base_app.system.id_user' }
          },
          {
            path: 'id_user_profile/list',
            name: 'IdUserProfile',
            component: () => import('@/views/id_user_profile/index.vue'),
            meta: { title: '用户扩展信息', i18nKey: 'menu.base_app.system.id_user_profile' }
          },
          {
            path: 'id_user_org/list',
            name: 'IdUserOrg',
            component: () => import('@/views/id_user_org/index.vue'),
            meta: { title: '用户-组织关联', i18nKey: 'menu.base_app.system.id_user_org' }
          },
          {
            path: 'id_user_position/list',
            name: 'IdUserPosition',
            component: () => import('@/views/id_user_position/index.vue'),
            meta: { title: '用户-岗位关联', i18nKey: 'menu.base_app.system.id_user_position' }
          },
          {
            path: 'id_role/list',
            name: 'IdRole',
            component: () => import('@/views/id_role/index.vue'),
            meta: { title: '角色主表', i18nKey: 'menu.base_app.system.id_role' }
          },
          {
            path: 'id_role_permission/list',
            name: 'IdRolePermission',
            component: () => import('@/views/id_role_permission/index.vue'),
            meta: { title: '角色-权限关联', i18nKey: 'menu.base_app.system.id_role_permission' }
          },
          {
            path: 'id_user_role/list',
            name: 'IdUserRole',
            component: () => import('@/views/id_user_role/index.vue'),
            meta: { title: '用户-角色关联', i18nKey: 'menu.base_app.system.id_user_role' }
          },
          {
            path: 'id_role_data_scope/list',
            name: 'IdRoleDataScope',
            component: () => import('@/views/id_role_data_scope/index.vue'),
            meta: { title: '角色数据范围规则', i18nKey: 'menu.base_app.system.id_role_data_scope' }
          },
          {
            path: 'cfg_dict_item/list',
            name: 'CfgDictItem',
            component: () => import('@/views/cfg_dict_item/index.vue'),
            meta: { title: '字典项', i18nKey: 'menu.base_app.system.cfg_dict_item' }
          },
          {
            path: 'aud_login_log/list',
            name: 'AudLoginLog',
            component: () => import('@/views/aud_login_log/index.vue'),
            meta: { title: '登录日志', i18nKey: 'menu.base_app.system.aud_login_log' }
          },
          {
            path: 'aud_operation_log/list',
            name: 'AudOperationLog',
            component: () => import('@/views/aud_operation_log/index.vue'),
            meta: { title: '操作日志', i18nKey: 'menu.base_app.system.aud_operation_log' }
          },
          {
            path: 'aud_exception_log/list',
            name: 'AudExceptionLog',
            component: () => import('@/views/aud_exception_log/index.vue'),
            meta: { title: '异常日志', i18nKey: 'menu.base_app.system.aud_exception_log' }
          }
        ]
      },
      {
        path: 'other',
        component: GroupView,
        meta: { title: '其他', i18nKey: 'menu.base_app.other' },
        children: [
          {
            path: 'id_org/list',
            name: 'IdOrg',
            component: () => import('@/views/id_org/index.vue'),
            meta: { title: '组织架构', i18nKey: 'menu.base_app.other.id_org' }
          },
          {
            path: 'id_position/list',
            name: 'IdPosition',
            component: () => import('@/views/id_position/index.vue'),
            meta: { title: '岗位主表', i18nKey: 'menu.base_app.other.id_position' }
          },
          {
            path: 'id_permission/list',
            name: 'IdPermission',
            component: () => import('@/views/id_permission/index.vue'),
            meta: { title: '权限项', i18nKey: 'menu.base_app.other.id_permission' }
          },
          {
            path: 'id_session/list',
            name: 'IdSession',
            component: () => import('@/views/id_session/index.vue'),
            meta: { title: '在线会话（令牌落库）', i18nKey: 'menu.base_app.other.id_session' }
          },
          {
            path: 'cfg_file/list',
            name: 'CfgFile',
            component: () => import('@/views/cfg_file/index.vue'),
            meta: { title: '文件与附件', i18nKey: 'menu.base_app.other.cfg_file' }
          },
          {
            path: 'cfg_storage_config/list',
            name: 'CfgStorageConfig',
            component: () => import('@/views/cfg_storage_config/index.vue'),
            meta: { title: '存储配置', i18nKey: 'menu.base_app.other.cfg_storage_config' }
          }
        ]
      },
      {
        path: 'base',
        component: GroupView,
        meta: { title: '基础资料', i18nKey: 'menu.base_app.base' },
        children: [
          {
            path: 'cfg_dict_type/list',
            name: 'CfgDictType',
            component: () => import('@/views/cfg_dict_type/index.vue'),
            meta: { title: '字典类型', i18nKey: 'menu.base_app.base.cfg_dict_type' }
          },
          {
            path: 'cfg_config/list',
            name: 'CfgConfig',
            component: () => import('@/views/cfg_config/index.vue'),
            meta: { title: '系统参数', i18nKey: 'menu.base_app.base.cfg_config' }
          },
          {
            path: 'cfg_config_group/list',
            name: 'CfgConfigGroup',
            component: () => import('@/views/cfg_config_group/index.vue'),
            meta: { title: '参数分组', i18nKey: 'menu.base_app.base.cfg_config_group' }
          }
        ]
      },
      {
        path: 'dispatch',
        component: GroupView,
        meta: { title: '调度作业', i18nKey: 'menu.base_app.dispatch' },
        children: [
          {
            path: 'aud_scheduled_task/list',
            name: 'AudScheduledTask',
            component: () => import('@/views/aud_scheduled_task/index.vue'),
            meta: { title: '定时任务配置', i18nKey: 'menu.base_app.dispatch.aud_scheduled_task' }
          }
        ]
      }
    ]
  },
]
