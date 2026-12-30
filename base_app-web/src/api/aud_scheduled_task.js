import request, { toPageData } from '@/utils/request'

// 定时任务配置接口：aud_scheduled_task（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAudScheduledTaskList(params) {
  return request({
    url: '/api/demo/aud_scheduled_task/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAudScheduledTask(params) {
  return request({
    url: '/api/demo/aud_scheduled_task/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAudScheduledTaskDetail(id) {
  return request({
    url: `/api/demo/aud_scheduled_task/${id}`,
    method: 'get'
  })
}
export function createAudScheduledTask(data) {
  return request({
    url: '/api/demo/aud_scheduled_task',
    method: 'post',
    data
  })
}
export function updateAudScheduledTask(id, data) {
  return request({
    url: '/api/demo/aud_scheduled_task',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAudScheduledTask(id) {
  return request({
    url: `/api/demo/aud_scheduled_task/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====
