<template>
  <el-container class="layout-container">
    <el-aside width="200px" class="aside">
      <div class="logo">
        <h2>成绩分析系统</h2>
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        class="menu"
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
      >
        <el-menu-item index="/dashboard">
          <el-icon><HomeFilled /></el-icon>
          <span>首页</span>
        </el-menu-item>

        <el-sub-menu index="student" v-if="showMenu('admin') || showMenu('teacher')">
          <template #title>
            <el-icon><User /></el-icon>
            <span>学生管理</span>
          </template>
          <el-menu-item index="/student/list">学生列表</el-menu-item>
          <el-menu-item index="/student/add">添加学生</el-menu-item>
        </el-sub-menu>

        <el-menu-item index="/teacher/list" v-if="showMenu('admin')">
          <el-icon><UserFilled /></el-icon>
          <span>教师管理</span>
        </el-menu-item>

        <el-sub-menu index="score" v-if="showMenu('admin') || showMenu('teacher')">
          <template #title>
            <el-icon><Document /></el-icon>
            <span>成绩管理</span>
          </template>
          <el-menu-item index="/score/input">成绩录入</el-menu-item>
          <el-menu-item index="/score/query">成绩查询</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="analysis" v-if="showMenu('admin') || showMenu('teacher')">
          <template #title>
            <el-icon><DataLine /></el-icon>
            <span>成绩分析</span>
          </template>
          <el-menu-item index="/analysis/student">学生分析</el-menu-item>
          <el-menu-item index="/analysis/class">班级分析</el-menu-item>
          <el-menu-item index="/analysis/datascreen">数据大屏</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="parent" v-if="showMenu('admin') || showMenu('parent')">
          <template #title>
            <el-icon><User /></el-icon>
            <span>家长管理</span>
          </template>
          <el-menu-item index="/parent/bind" v-if="showMenu('parent')">绑定学生</el-menu-item>
          <el-menu-item index="/parent/audit" v-if="showMenu('admin')">审核绑定</el-menu-item>
        </el-sub-menu>

        <el-menu-item index="/system/notice">
          <el-icon><Bell /></el-icon>
          <span>公告管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="header">
        <div class="header-left">
          <span class="welcome">欢迎, {{ userInfo.name }}</span>
        </div>
        <div class="header-right">
          <el-tag type="info">{{ roleName }}</el-tag>
          <el-button type="danger" size="small" @click="handleLogout">
            退出登录
          </el-button>
        </div>
      </el-header>

      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessageBox } from 'element-plus'

const router = useRouter()
const route = useRoute()

const userInfo = ref({})

onMounted(() => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  userInfo.value = user
})

const activeMenu = computed(() => route.path)

const roleName = computed(() => {
  const roleMap = {
    admin: '管理员',
    teacher: '教师',
    student: '学生',
    parent: '家长'
  }
  return roleMap[userInfo.value.role] || '用户'
})

const showMenu = (role) => {
  return userInfo.value.role === role
}

const handleLogout = () => {
  ElMessageBox.confirm('确定退出登录吗?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    localStorage.removeItem('user')
    router.push('/login')
  }).catch(() => {})
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
}

.aside {
  background-color: #304156;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #263445;
}

.logo h2 {
  color: #fff;
  font-size: 18px;
  margin: 0;
}

.menu {
  border-right: none;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #fff;
  box-shadow: 0 1px 4px rgba(0,0,0,.1);
}

.header-left {
  display: flex;
  align-items: center;
}

.welcome {
  color: #333;
  font-size: 14px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 15px;
}

.main {
  background-color: #f5f7fa;
  padding: 20px;
}
</style>
