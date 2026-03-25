import request from '../utils/request'

export function getStudentAnalysis(studentId) {
  return request({
    url: `/analysis/student/${studentId}`,
    method: 'get'
  })
}

export function getClassAnalysis(classId) {
  return request({
    url: `/analysis/class/${classId}`,
    method: 'get'
  })
}

export function getGradeAnalysis() {
  return request({
    url: '/analysis/grade',
    method: 'get'
  })
}

export function getDataScreen() {
  return request({
    url: '/analysis/datascreen',
    method: 'get'
  })
}
