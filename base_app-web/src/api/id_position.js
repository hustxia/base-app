import request, { toPageData } from '@/utils/request'

// 岗位主表接口：id_position（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdPositionList(params) {
  return request({
    url: '/api/demo/id_position/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportIdPosition(params) {
  return request({
    url: '/api/demo/id_position/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdPositionDetail(id) {
  return request({
    url: `/api/demo/id_position/${id}`,
    method: 'get'
  })
}
export function createIdPosition(data) {
  return request({
    url: '/api/demo/id_position',
    method: 'post',
    data
  })
}
export function updateIdPosition(id, data) {
  return request({
    url: '/api/demo/id_position',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdPosition(id) {
  return request({
    url: `/api/demo/id_position/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
