import request, { toPageData } from '@/utils/request'

// 角色-权限关联接口：id_role_permission（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdRolePermissionList(params) {
  return request({
    url: '/api/demo/id_role_permission/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdRolePermissionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_role_permission/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdRolePermission(params) {
  return request({
    url: '/api/demo/id_role_permission/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdRolePermissionDetail(id) {
  return request({
    url: `/api/demo/id_role_permission/${id}`,
    method: 'get'
  })
}
export function createIdRolePermission(data) {
  return request({
    url: '/api/demo/id_role_permission',
    method: 'post',
    data
  })
}
export function updateIdRolePermission(id, data) {
  return request({
    url: '/api/demo/id_role_permission',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdRolePermission(id) {
  return request({
    url: `/api/demo/id_role_permission/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
