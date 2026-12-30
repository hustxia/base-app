import request, { toPageData } from '@/utils/request'

// 用户-岗位关联接口：id_user_position（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdUserPositionList(params) {
  return request({
    url: '/api/demo/id_user_position/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdUserPositionOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_user_position/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdUserPosition(params) {
  return request({
    url: '/api/demo/id_user_position/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdUserPositionDetail(id) {
  return request({
    url: `/api/demo/id_user_position/${id}`,
    method: 'get'
  })
}
export function createIdUserPosition(data) {
  return request({
    url: '/api/demo/id_user_position',
    method: 'post',
    data
  })
}
export function updateIdUserPosition(id, data) {
  return request({
    url: '/api/demo/id_user_position',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdUserPosition(id) {
  return request({
    url: `/api/demo/id_user_position/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
