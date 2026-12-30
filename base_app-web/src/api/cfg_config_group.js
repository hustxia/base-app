import request, { toPageData } from '@/utils/request'

// 参数分组接口：cfg_config_group（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCfgConfigGroupList(params) {
  return request({
    url: '/api/demo/cfg_config_group/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCfgConfigGroup(params) {
  return request({
    url: '/api/demo/cfg_config_group/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCfgConfigGroupDetail(id) {
  return request({
    url: `/api/demo/cfg_config_group/${id}`,
    method: 'get'
  })
}
export function createCfgConfigGroup(data) {
  return request({
    url: '/api/demo/cfg_config_group',
    method: 'post',
    data
  })
}
export function updateCfgConfigGroup(id, data) {
  return request({
    url: '/api/demo/cfg_config_group',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCfgConfigGroup(id) {
  return request({
    url: `/api/demo/cfg_config_group/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
