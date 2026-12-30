import request, { toPageData } from '@/utils/request'

// 用户主表接口：id_user（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdUserList(params) {
  return request({
    url: '/api/demo/id_user/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportIdUser(params) {
  return request({
    url: '/api/demo/id_user/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdUserDetail(id) {
  return request({
    url: `/api/demo/id_user/${id}`,
    method: 'get'
  })
}
export function createIdUser(data) {
  return request({
    url: '/api/demo/id_user',
    method: 'post',
    data
  })
}
export function updateIdUser(id, data) {
  return request({
    url: '/api/demo/id_user',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdUser(id) {
  return request({
    url: `/api/demo/id_user/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
