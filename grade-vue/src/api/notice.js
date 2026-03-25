import request from '@/utils/request'

export function getNoticePage(params) {
  return request({
    url: '/notice/page',
    method: 'get',
    params
  })
}

export function addNotice(data) {
  return request({
    url: '/notice',
    method: 'post',
    data
  })
}

export function deleteNotice(id) {
  return request({
    url: `/notice/${id}`,
    method: 'delete'
  })
}

export function getMessagePage(params) {
  return request({
    url: '/message/page',
    method: 'get',
    params
  })
}

export function sendMessage(data) {
  return request({
    url: '/message',
    method: 'post',
    data
  })
}

export function markMessageRead(id) {
  return request({
    url: `/message/read/${id}`,
    method: 'put'
  })
}

export function deleteMessage(id) {
  return request({
    url: `/message/${id}`,
    method: 'delete'
  })
}
