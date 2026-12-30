import request, { toPageData } from '@/utils/request'

// 角色数据范围规则接口：id_role_data_scope（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdRoleDataScopeList(params) {
  return request({
    url: '/api/demo/id_role_data_scope/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdRoleDataScopeOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_role_data_scope/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdRoleDataScope(params) {
  return request({
    url: '/api/demo/id_role_data_scope/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdRoleDataScopeDetail(id) {
  return request({
    url: `/api/demo/id_role_data_scope/${id}`,
    method: 'get'
  })
}
export function createIdRoleDataScope(data) {
  return request({
    url: '/api/demo/id_role_data_scope',
    method: 'post',
    data
  })
}
export function updateIdRoleDataScope(id, data) {
  return request({
    url: '/api/demo/id_role_data_scope',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdRoleDataScope(id) {
  return request({
    url: `/api/demo/id_role_data_scope/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
