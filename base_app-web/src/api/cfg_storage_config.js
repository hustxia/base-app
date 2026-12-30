import request, { toPageData } from '@/utils/request'

// 存储配置接口：cfg_storage_config（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCfgStorageConfigList(params) {
  return request({
    url: '/api/demo/cfg_storage_config/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCfgStorageConfig(params) {
  return request({
    url: '/api/demo/cfg_storage_config/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCfgStorageConfigDetail(id) {
  return request({
    url: `/api/demo/cfg_storage_config/${id}`,
    method: 'get'
  })
}
export function createCfgStorageConfig(data) {
  return request({
    url: '/api/demo/cfg_storage_config',
    method: 'post',
    data
  })
}
export function updateCfgStorageConfig(id, data) {
  return request({
    url: '/api/demo/cfg_storage_config',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCfgStorageConfig(id) {
  return request({
    url: `/api/demo/cfg_storage_config/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
