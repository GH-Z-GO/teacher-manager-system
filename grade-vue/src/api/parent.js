import request from '../utils/request'

export function getBindingList() {
  return request({
    url: '/parent/binding/list',
    method: 'get'
  })
}

export function getStudentBindings(studentId) {
  return request({
    url: `/parent/binding/student/${studentId}`,
    method: 'get'
  })
}

export function applyBinding(parentId, studentId) {
  return request({
    url: '/parent/binding/apply',
    method: 'post',
    params: { parentId, studentId }
  })
}

export function auditBinding(bindingId, status, auditorId) {
  return request({
    url: '/parent/binding/audit',
    method: 'post',
    params: { bindingId, status, auditorId }
  })
}
