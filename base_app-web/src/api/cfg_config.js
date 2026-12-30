import request, { toPageData } from '@/utils/request'

// 系统参数接口：cfg_config（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCfgConfigList(params) {
  return request({
    url: '/api/demo/cfg_config/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCfgConfig(params) {
  return request({
    url: '/api/demo/cfg_config/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCfgConfigDetail(id) {
  return request({
    url: `/api/demo/cfg_config/${id}`,
    method: 'get'
  })
}
export function createCfgConfig(data) {
  return request({
    url: '/api/demo/cfg_config',
    method: 'post',
    data
  })
}
export function updateCfgConfig(id, data) {
  return request({
    url: '/api/demo/cfg_config',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCfgConfig(id) {
  return request({
    url: `/api/demo/cfg_config/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
