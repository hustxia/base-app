import request, { toPageData } from '@/utils/request'

// 权限项接口：id_permission（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdPermissionList(params) {
  return request({
    url: '/api/demo/id_permission/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportIdPermission(params) {
  return request({
    url: '/api/demo/id_permission/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdPermissionDetail(id) {
  return request({
    url: `/api/demo/id_permission/${id}`,
    method: 'get'
  })
}
export function createIdPermission(data) {
  return request({
    url: '/api/demo/id_permission',
    method: 'post',
    data
  })
}
export function updateIdPermission(id, data) {
  return request({
    url: '/api/demo/id_permission',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdPermission(id) {
  return request({
    url: `/api/demo/id_permission/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
