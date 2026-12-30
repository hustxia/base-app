import request, { toPageData } from '@/utils/request'

// 用户-角色关联接口：id_user_role（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdUserRoleList(params) {
  return request({
    url: '/api/demo/id_user_role/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdUserRoleOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_user_role/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdUserRole(params) {
  return request({
    url: '/api/demo/id_user_role/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdUserRoleDetail(id) {
  return request({
    url: `/api/demo/id_user_role/${id}`,
    method: 'get'
  })
}
export function createIdUserRole(data) {
  return request({
    url: '/api/demo/id_user_role',
    method: 'post',
    data
  })
}
export function updateIdUserRole(id, data) {
  return request({
    url: '/api/demo/id_user_role',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdUserRole(id) {
  return request({
    url: `/api/demo/id_user_role/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
