<template>
  <div class="notice-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>公告列表</span>
          <el-button type="primary" @click="handleAdd" v-if="isAdmin">
            <el-icon><Plus /></el-icon> 发布公告
          </el-button>
        </div>
      </template>

      <el-table :data="tableData" stripe border>
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <el-tag :type="getTypeColor(row.type)">
              {{ getTypeText(row.type) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="publishTime" label="发布时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleView(row)">
              查看
            </el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)" v-if="isAdmin">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="viewDialogVisible" title="公告详情" width="600px">
      <div class="notice-content" v-if="currentNotice">
        <h3>{{ currentNotice.title }}</h3>
        <div class="notice-meta">
          <el-tag :type="getTypeColor(currentNotice.type)">
            {{ getTypeText(currentNotice.type) }}
          </el-tag>
          <span class="publish-time">发布时间: {{ currentNotice.publishTime }}</span>
        </div>
        <el-divider />
        <div class="notice-body" v-html="currentNotice.content"></div>
      </div>
    </el-dialog>

    <el-dialog v-model="addDialogVisible" title="发布公告" width="500px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="form.type">
            <el-option label="普通" value="general" />
            <el-option label="重要" value="important" />
            <el-option label="紧急" value="urgent" />
          </el-select>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="6" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="addDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">发布</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'

const tableData = ref([])
const viewDialogVisible = ref(false)
const addDialogVisible = ref(false)
const currentNotice = ref(null)
const formRef = ref()

const form = reactive({
  title: '',
  type: 'general',
  content: ''
})

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  type: [{ required: true, message: '请选择类型', trigger: 'change' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

const user = JSON.parse(localStorage.getItem('user') || '{}')
const isAdmin = computed(() => user.role === 'admin')

const loadData = async () => {
  try {
    const res = await request({ url: '/notice/list', method: 'get' })
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleView = (row) => {
  currentNotice.value = row
  viewDialogVisible.value = true
}

const handleAdd = () => {
  form.title = ''
  form.type = 'general'
  form.content = ''
  addDialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定删除该公告吗?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await request({ url: `/notice/delete/${row.id}`, method: 'delete' })
      ElMessage.success('删除成功')
      loadData()
    } catch (error) {
      console.error(error)
    }
  }).catch(() => {})
}

const handleSubmit = async () => {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await request({ url: '/notice/add', method: 'post', data: form })
        ElMessage.success('发布成功')
        addDialogVisible.value = false
        loadData()
      } catch (error) {
        console.error(error)
      }
    }
  })
}

const getTypeColor = (type) => {
  const colorMap = {
    general: 'info',
    important: 'warning',
    urgent: 'danger'
  }
  return colorMap[type] || 'info'
}

const getTypeText = (type) => {
  const textMap = {
    general: '普通',
    important: '重要',
    urgent: '紧急'
  }
  return textMap[type] || type
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.notice-list {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.notice-content h3 {
  margin-bottom: 15px;
  color: #333;
}

.notice-meta {
  display: flex;
  align-items: center;
  gap: 15px;
  color: #999;
  font-size: 14px;
}

.notice-body {
  line-height: 1.8;
  color: #666;
}
</style>
