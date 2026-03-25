<template>
  <div class="student-analysis">
    <el-card>
      <template #header>
        <span>学生成绩分析</span>
      </template>

      <el-form inline>
        <el-form-item label="选择学生">
          <el-select v-model="studentId" placeholder="请选择学生" @change="loadAnalysis">
            <el-option v-for="stu in studentList" :key="stu.id" :label="stu.name" :value="stu.id" />
          </el-select>
        </el-form-item>
      </el-form>

      <el-row :gutter="20" v-if="analysisData.totalExams > 0">
        <el-col :span="6">
          <el-statistic title="考试次数" :value="analysisData.totalExams" />
        </el-col>
        <el-col :span="6">
          <el-statistic title="平均分" :value="analysisData.averageScore" />
        </el-col>
        <el-col :span="6">
          <el-statistic title="最高分" :value="analysisData.maxScore" />
        </el-col>
        <el-col :span="6">
          <el-statistic title="最低分" :value="analysisData.minScore" />
        </el-col>
      </el-row>

      <el-table :data="analysisData.scores" stripe border style="margin-top: 20px;" v-if="analysisData.scores">
        <el-table-column prop="examName" label="考试名称" />
        <el-table-column prop="subjectName" label="科目" />
        <el-table-column prop="score" label="成绩" />
        <el-table-column prop="rank" label="排名" />
      </el-table>

      <div ref="chartRef" style="height: 300px; margin-top: 20px;" v-if="analysisData.scores?.length > 0"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import request from '../../utils/request'
import { getStudentList } from '../../api/user'
import { getStudentAnalysis } from '../../api/analysis'

const studentId = ref(null)
const studentList = ref([])
const analysisData = reactive({
  totalExams: 0,
  averageScore: 0,
  maxScore: 0,
  minScore: 0,
  scores: []
})

const chartRef = ref()
let chart = null

const loadStudentList = async () => {
  try {
    const res = await getStudentList()
    studentList.value = res.data
    if (studentList.value.length > 0) {
      studentId.value = studentList.value[0].id
      loadAnalysis()
    }
  } catch (error) {
    console.error(error)
  }
}

const loadAnalysis = async () => {
  if (!studentId.value) return
  try {
    const res = await getStudentAnalysis(studentId.value)
    Object.assign(analysisData, res.data)
    initChart()
  } catch (error) {
    console.error(error)
  }
}

const initChart = () => {
  if (!chartRef.value || !analysisData.scores?.length) return
  if (chart) chart.dispose()
  chart = echarts.init(chartRef.value)
  
  chart.setOption({
    title: { text: '成绩趋势', left: 'center' },
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: analysisData.scores.map(item => item.examName)
    },
    yAxis: { type: 'value', min: 0, max: 100 },
    series: [{
      type: 'line',
      data: analysisData.scores.map(item => item.score),
      itemStyle: { color: '#409EFF' },
      areaStyle: { color: 'rgba(64, 158, 255, 0.2)' }
    }]
  })
}

onMounted(() => {
  loadStudentList()
})

onUnmounted(() => {
  chart?.dispose()
})
</script>

<style scoped>
.student-analysis {
  padding: 20px;
}
</style>
