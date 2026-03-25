import request from '../utils/request'

export function getScoreList(params) {
  return request({
    url: '/score/list',
    method: 'get',
    params
  })
}

export function getStudentScores(studentId) {
  return request({
    url: `/score/student/${studentId}`,
    method: 'get'
  })
}

export function addScore(data) {
  return request({
    url: '/score/add',
    method: 'post',
    data
  })
}

export function updateScore(data) {
  return request({
    url: '/score/update',
    method: 'put',
    data
  })
}

export function deleteScore(id) {
  return request({
    url: `/score/delete/${id}`,
    method: 'delete'
  })
}
