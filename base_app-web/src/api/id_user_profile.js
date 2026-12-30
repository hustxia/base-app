import request, { toPageData } from '@/utils/request'

// 用户扩展信息接口：id_user_profile（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getIdUserProfileList(params) {
  return request({
    url: '/api/demo/id_user_profile/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getIdUserProfileOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/id_user_profile/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportIdUserProfile(params) {
  return request({
    url: '/api/demo/id_user_profile/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getIdUserProfileDetail(id) {
  return request({
    url: `/api/demo/id_user_profile/${id}`,
    method: 'get'
  })
}
export function createIdUserProfile(data) {
  return request({
    url: '/api/demo/id_user_profile',
    method: 'post',
    data
  })
}
export function updateIdUserProfile(id, data) {
  return request({
    url: '/api/demo/id_user_profile',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteIdUserProfile(id) {
  return request({
    url: `/api/demo/id_user_profile/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
