import request, { toPageData } from '@/utils/request'

// 操作日志接口：aud_operation_log（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAudOperationLogList(params) {
  return request({
    url: '/api/demo/aud_operation_log/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAudOperationLog(params) {
  return request({
    url: '/api/demo/aud_operation_log/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAudOperationLogDetail(id) {
  return request({
    url: `/api/demo/aud_operation_log/${id}`,
    method: 'get'
  })
}
export function createAudOperationLog(data) {
  return request({
    url: '/api/demo/aud_operation_log',
    method: 'post',
    data
  })
}
export function updateAudOperationLog(id, data) {
  return request({
    url: '/api/demo/aud_operation_log',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAudOperationLog(id) {
  return request({
    url: `/api/demo/aud_operation_log/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
