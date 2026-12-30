import request, { toPageData } from '@/utils/request'

// 在线会话（令牌落库）接口：id_session（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdSessionList(params) {
  return request({
    url: '/api/demo/id_session/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdSessionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_session/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdSession(params) {
  return request({
    url: '/api/demo/id_session/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdSessionDetail(id) {
  return request({
    url: `/api/demo/id_session/${id}`,
    method: 'get'
  })
}
export function createIdSession(data) {
  return request({
    url: '/api/demo/id_session',
    method: 'post',
    data
  })
}
export function updateIdSession(id, data) {
  return request({
    url: '/api/demo/id_session',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdSession(id) {
  return request({
    url: `/api/demo/id_session/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
