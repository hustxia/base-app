import request, { toPageData } from '@/utils/request'

// 字典类型接口：cfg_dict_type（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCfgDictTypeList(params) {
  return request({
    url: '/api/demo/cfg_dict_type/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCfgDictType(params) {
  return request({
    url: '/api/demo/cfg_dict_type/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCfgDictTypeDetail(id) {
  return request({
    url: `/api/demo/cfg_dict_type/${id}`,
    method: 'get'
  })
}
export function createCfgDictType(data) {
  return request({
    url: '/api/demo/cfg_dict_type',
    method: 'post',
    data
  })
}
export function updateCfgDictType(id, data) {
  return request({
    url: '/api/demo/cfg_dict_type',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCfgDictType(id) {
  return request({
    url: `/api/demo/cfg_dict_type/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
