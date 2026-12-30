import request, { toPageData } from '@/utils/request'

// 用户-组织关联接口：id_user_org（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdUserOrgList(params) {
  return request({
    url: '/api/demo/id_user_org/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdUserOrgOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_user_org/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdUserOrg(params) {
  return request({
    url: '/api/demo/id_user_org/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdUserOrgDetail(id) {
  return request({
    url: `/api/demo/id_user_org/${id}`,
    method: 'get'
  })
}
export function createIdUserOrg(data) {
  return request({
    url: '/api/demo/id_user_org',
    method: 'post',
    data
  })
}
export function updateIdUserOrg(id, data) {
  return request({
    url: '/api/demo/id_user_org',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdUserOrg(id) {
  return request({
    url: `/api/demo/id_user_org/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
