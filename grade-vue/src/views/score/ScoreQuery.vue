<template>
  <div class="score-query">
    <el-card>
      <template #header>
        <span>成绩查询</span>
      </template>

      <el-form :model="searchForm" inline>
        <el-form-item label="学号">
          <el-input v-model="searchForm.studentNo" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="searchForm.studentName" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="考试">
          <el-select v-model="searchForm.examId" placeholder="请选择考试" clearable>
            <el-option v-for="exam in examList" :key="exam.id" :label="exam.examName" :value="exam.id" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" stripe border>
        <el-table-column prop="studentNo" label="学号" width="120" />
        <el-table-column prop="studentName" label="学生姓名" width="100" />
        <el-table-column prop="className" label="班级" width="120" />
        <el-table-column prop="examName" label="考试名称" />
        <el-table-column prop="subjectName" label="科目" width="100" />
        <el-table-column prop="score" label="成绩" width="100">
          <template #default="{ row }">
            <el-tag :type="getScoreType(row.score)">{{ row.score }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="rank" label="排名" width="80" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="pagination.currentPage"
        v-model:page-size="pagination.pageSize"
        :total="pagination.total"
        @current-change="handlePageChange"
        layout="total, prev, pager, next"
        style="margin-top: 20px;"
      />
    </el-card>

    <el-dialog v-model="dialogVisible" title="编辑成绩" width="400px">
      <el-form ref="formRef" :model="form" label-width="80px">
        <el-form-item label="成绩">
          <el-input-number v-model="form.score" :min="0" :max="100" :precision="1" />
        </el-form-item>
        <el-form-item label="排名">
          <el-input v-model="form.rank" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'

const tableData = ref([])
const examList = ref([])
const dialogVisible = ref(false)
const formRef = ref()

const searchForm = reactive({
  studentNo: '',
  studentName: '',
  examId: null
})

const form = reactive({
  id: null,
  score: 0,
  rank: ''
})

const pagination = reactive({
  currentPage: 1,
  pageSize: 10,
  total: 0
})

const loadExamList = async () => {
  try {
    const res = await request({ url: '/exam/list', method: 'get' })
    examList.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleSearch = async () => {
  try {
    const res = await request({
      url: '/score/list',
      method: 'get',
      params: searchForm
    })
    tableData.value = res.data
    pagination.total = res.data.length
  } catch (error) {
    console.error(error)
  }
}

const handleReset = () => {
  searchForm.studentNo = ''
  searchForm.studentName = ''
  searchForm.examId = null
  handleSearch()
}

const getScoreType = (score) => {
  if (score >= 90) return 'success'
  if (score >= 80) return ''
  if (score >= 60) return 'warning'
  return 'danger'
}

const handleEdit = (row) => {
  Object.assign(form, {
    id: row.id,
    score: row.score,
    rank: row.rank
  })
  dialogVisible.value = true
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定删除该成绩吗?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await request({ url: `/score/delete/${row.id}`, method: 'delete' })
      ElMessage.success('删除成功')
      handleSearch()
    } catch (error) {
      console.error(error)
    }
  }).catch(() => {})
}

const handleSubmit = async () => {
  try {
    await request({ url: '/score/update', method: 'put', data: form })
    ElMessage.success('更新成功')
    dialogVisible.value = false
    handleSearch()
  } catch (error) {
    console.error(error)
  }
}

const handlePageChange = () => {
  handleSearch()
}

onMounted(() => {
  loadExamList()
  handleSearch()
})
</script>

<style scoped>
.score-query {
  padding: 20px;
}
</style>
