import request, { toPageData } from '@/utils/request'

// 角色主表接口：id_role（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdRoleList(params) {
  return request({
    url: '/api/demo/id_role/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportIdRole(params) {
  return request({
    url: '/api/demo/id_role/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdRoleDetail(id) {
  return request({
    url: `/api/demo/id_role/${id}`,
    method: 'get'
  })
}
export function createIdRole(data) {
  return request({
    url: '/api/demo/id_role',
    method: 'post',
    data
  })
}
export function updateIdRole(id, data) {
  return request({
    url: '/api/demo/id_role',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdRole(id) {
  return request({
    url: `/api/demo/id_role/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
