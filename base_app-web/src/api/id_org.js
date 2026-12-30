import request, { toPageData } from '@/utils/request'

// 组织架构接口：id_org（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdOrgList(params) {
  return request({
    url: '/api/demo/id_org/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportIdOrg(params) {
  return request({
    url: '/api/demo/id_org/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdOrgDetail(id) {
  return request({
    url: `/api/demo/id_org/${id}`,
    method: 'get'
  })
}
export function createIdOrg(data) {
  return request({
    url: '/api/demo/id_org',
    method: 'post',
    data
  })
}
export function updateIdOrg(id, data) {
  return request({
    url: '/api/demo/id_org',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdOrg(id) {
  return request({
    url: `/api/demo/id_org/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
