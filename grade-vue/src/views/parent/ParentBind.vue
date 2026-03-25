<template>
  <div class="parent-bind">
    <el-card>
      <template #header>
        <span>绑定学生</span>
      </template>

      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="学生学号" prop="studentNo">
          <el-input v-model="form.studentNo" placeholder="请输入要绑定的学生学号" />
        </el-form-item>
        <el-form-item label="学生姓名" prop="studentName">
          <el-input v-model="form.studentName" placeholder="请输入学生姓名" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询学生</el-button>
        </el-form-item>
      </el-form>

      <el-divider v-if="foundStudent" />

      <div v-if="foundStudent" class="student-info">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="学号">{{ foundStudent.studentNo }}</el-descriptions-item>
          <el-descriptions-item label="姓名">{{ foundStudent.name }}</el-descriptions-item>
          <el-descriptions-item label="班级">{{ foundStudent.className }}</el-descriptions-item>
          <el-descriptions-item label="年级">{{ foundStudent.grade }}</el-descriptions-item>
        </el-descriptions>
        <div class="bind-action">
          <el-button type="primary" size="large" @click="handleBind">
            申请绑定
          </el-button>
        </div>
      </div>
    </el-card>

    <el-card style="margin-top: 20px;">
      <template #header>
        <span>我的绑定</span>
      </template>

      <el-table :data="bindingList" stripe border>
        <el-table-column prop="studentName" label="学生姓名" />
        <el-table-column prop="studentNo" label="学号" />
        <el-table-column prop="status" label="状态">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="auditTime" label="审核时间" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getBindingList, applyBinding } from '../../api/parent'
import { getStudentList } from '../../api/user'

const formRef = ref()
const form = reactive({
  studentNo: '',
  studentName: ''
})

const rules = {
  studentNo: [{ required: true, message: '请输入学生学号', trigger: 'blur' }],
  studentName: [{ required: true, message: '请输入学生姓名', trigger: 'blur' }]
}

const foundStudent = ref(null)
const bindingList = ref([])
const studentList = ref([])

const loadBindingList = async () => {
  try {
    const res = await getBindingList()
    const user = JSON.parse(localStorage.getItem('user') || '{}')
    bindingList.value = res.data.filter(item => item.parentId === user.parentId)
  } catch (error) {
    console.error(error)
  }
}

const handleSearch = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await loadStudentList()
        const student = studentList.value.find(
          s => s.studentNo === form.studentNo && s.name === form.studentName
        )
        if (student) {
          foundStudent.value = student
          ElMessage.success('找到该学生')
        } else {
          foundStudent.value = null
          ElMessage.warning('未找到该学生')
        }
      } catch (error) {
        console.error(error)
      }
    }
  })
}

const loadStudentList = async () => {
  try {
    const res = await getStudentList()
    studentList.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleBind = async () => {
  const user = JSON.parse(localStorage.getItem('user') || '{}')
  if (!user.parentId) {
    ElMessage.error('用户信息不完整')
    return
  }
  try {
    await applyBinding(user.parentId, foundStudent.value.id)
    ElMessage.success('绑定申请已提交，请等待审核')
    foundStudent.value = null
    form.studentNo = ''
    form.studentName = ''
    loadBindingList()
  } catch (error) {
    console.error(error)
  }
}

const getStatusType = (status) => {
  const typeMap = {
    pending: 'warning',
    approved: 'success',
    rejected: 'danger'
  }
  return typeMap[status] || 'info'
}

const getStatusText = (status) => {
  const textMap = {
    pending: '待审核',
    approved: '已通过',
    rejected: '已拒绝'
  }
  return textMap[status] || status
}

onMounted(() => {
  loadBindingList()
})
</script>

<style scoped>
.parent-bind {
  padding: 20px;
}

.student-info {
  margin-top: 20px;
  padding: 20px;
  background: #f5f7fa;
  border-radius: 8px;
}

.bind-action {
  margin-top: 20px;
  text-align: center;
}
</style>
