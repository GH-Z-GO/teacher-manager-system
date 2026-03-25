import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/',
    component: () => import('../views/Layout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue')
      },
      {
        path: 'student/list',
        name: 'StudentList',
        component: () => import('../views/student/StudentList.vue')
      },
      {
        path: 'student/add',
        name: 'StudentAdd',
        component: () => import('../views/student/StudentAdd.vue')
      },
      {
        path: 'teacher/list',
        name: 'TeacherList',
        component: () => import('../views/teacher/TeacherList.vue')
      },
      {
        path: 'score/input',
        name: 'ScoreInput',
        component: () => import('../views/score/ScoreInput.vue')
      },
      {
        path: 'score/query',
        name: 'ScoreQuery',
        component: () => import('../views/score/ScoreQuery.vue')
      },
      {
        path: 'analysis/student',
        name: 'StudentAnalysis',
        component: () => import('../views/analysis/StudentAnalysis.vue')
      },
      {
        path: 'analysis/class',
        name: 'ClassAnalysis',
        component: () => import('../views/analysis/ClassAnalysis.vue')
      },
      {
        path: 'analysis/datascreen',
        name: 'DataScreen',
        component: () => import('../views/analysis/DataScreen.vue')
      },
      {
        path: 'parent/bind',
        name: 'ParentBind',
        component: () => import('../views/parent/ParentBind.vue')
      },
      {
        path: 'parent/audit',
        name: 'BindingAudit',
        component: () => import('../views/parent/BindingAudit.vue')
      },
      {
        path: 'system/notice',
        name: 'NoticeList',
        component: () => import('../views/system/NoticeList.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  if (to.path !== '/login' && !user.id) {
    next('/login')
  } else {
    next()
  }
})

export default router
