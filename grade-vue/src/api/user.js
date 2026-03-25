import request from '../utils/request'

export function getStudentList() {
  return request({
    url: '/student/list',
    method: 'get'
  })
}

export function getStudentDetail(id) {
  return request({
    url: `/student/detail/${id}`,
    method: 'get'
  })
}

export function addStudent(data) {
  return request({
    url: '/student/add',
    method: 'post',
    data
  })
}

export function updateStudent(data) {
  return request({
    url: '/student/update',
    method: 'put',
    data
  })
}

export function deleteStudent(id) {
  return request({
    url: `/student/delete/${id}`,
    method: 'delete'
  })
}
