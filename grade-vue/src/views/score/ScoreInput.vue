<template>
  <div class="score-input">
    <el-card>
      <template #header>
        <span>成绩录入</span>
      </template>

      <el-form :model="searchForm" inline>
        <el-form-item label="考试">
          <el-select v-model="searchForm.examId" placeholder="请选择考试" @change="handleSearch">
            <el-option v-for="exam in examList" :key="exam.id" :label="exam.examName" :value="exam.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="班级">
          <el-select v-model="searchForm.classId" placeholder="请选择班级" @change="handleSearch">
            <el-option v-for="cls in classList" :key="cls.id" :label="cls.className" :value="cls.id" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" stripe border>
        <el-table-column prop="studentNo" label="学号" width="120" />
        <el-table-column prop="studentName" label="学生姓名" width="100" />
        <el-table-column prop="className" label="班级" width="120" />
        <el-table-column prop="subjectName" label="科目" width="100" />
        <el-table-column label="成绩" width="150">
          <template #default="{ row }">
            <el-input-number 
              v-model="row.score" 
              :min="0" 
              :max="100" 
              :precision="1"
              controls-position="right"
            />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleSave(row)">
              保存
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

const tableData = ref([])
const examList = ref([])
const classList = ref([])

const searchForm = reactive({
  examId: null,
  classId: null
})

const loadExamList = async () => {
  try {
    const res = await request({ url: '/exam/list', method: 'get' })
    examList.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const loadClassList = async () => {
  try {
    const res = await request({ url: '/class/list', method: 'get' })
    classList.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleSearch = async () => {
  if (!searchForm.examId) {
    ElMessage.warning('请选择考试')
    return
  }
  try {
    const res = await request({
      url: '/score/list',
      method: 'get',
      params: searchForm
    })
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleSave = async (row) => {
  try {
    if (row.id) {
      await request({ url: '/score/update', method: 'put', data: row })
    } else {
      await request({ url: '/score/add', method: 'post', data: row })
    }
    ElMessage.success('保存成功')
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  loadExamList()
  loadClassList()
})
</script>

<style scoped>
.score-input {
  padding: 20px;
}

.el-input-number {
  width: 130px;
}
</style>
