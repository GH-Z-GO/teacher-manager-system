<template>
  <div class="class-analysis">
    <el-card>
      <template #header>
        <span>班级成绩分析</span>
      </template>

      <el-form inline>
        <el-form-item label="选择班级">
          <el-select v-model="classId" placeholder="请选择班级" @change="loadAnalysis">
            <el-option v-for="cls in classList" :key="cls.id" :label="cls.className" :value="cls.id" />
          </el-select>
        </el-form-item>
      </el-form>

      <el-row :gutter="20" v-if="analysisData.studentCount > 0">
        <el-col :span="8">
          <el-statistic title="班级人数" :value="analysisData.studentCount" />
        </el-col>
        <el-col :span="8">
          <el-statistic title="班级平均分" :value="analysisData.averageScore" />
        </el-col>
      </el-row>

      <el-table :data="analysisData.subjectAnalysis" stripe border style="margin-top: 20px;" v-if="analysisData.subjectAnalysis">
        <el-table-column prop="subjectName" label="科目" />
        <el-table-column prop="average" label="平均分" />
        <el-table-column prop="max" label="最高分" />
        <el-table-column prop="min" label="最低分" />
      </el-table>

      <div ref="chartRef" style="height: 300px; margin-top: 20px;" v-if="analysisData.subjectAnalysis?.length > 0"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import request from '../../utils/request'
import { getClassAnalysis } from '../../api/analysis'

const classId = ref(null)
const classList = ref([])
const analysisData = reactive({
  studentCount: 0,
  averageScore: 0,
  subjectAnalysis: []
})

const chartRef = ref()
let chart = null

const loadClassList = async () => {
  try {
    const res = await request({ url: '/class/list', method: 'get' })
    classList.value = res.data
    if (classList.value.length > 0) {
      classId.value = classList.value[0].id
      loadAnalysis()
    }
  } catch (error) {
    console.error(error)
  }
}

const loadAnalysis = async () => {
  if (!classId.value) return
  try {
    const res = await getClassAnalysis(classId.value)
    Object.assign(analysisData, res.data)
    nextTick(() => {
      initChart()
    })
  } catch (error) {
    console.error(error)
  }
}

const initChart = () => {
  if (!chartRef.value || !analysisData.subjectAnalysis?.length) return
  if (chart) chart.dispose()
  chart = echarts.init(chartRef.value)
  
  chart.setOption({
    title: { text: '各科目平均分', left: 'center' },
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: analysisData.subjectAnalysis.map(item => item.subjectName)
    },
    yAxis: { type: 'value', min: 0, max: 100 },
    series: [{
      type: 'bar',
      data: analysisData.subjectAnalysis.map(item => item.average),
      itemStyle: { color: '#67C23A' }
    }]
  })
}

onMounted(() => {
  loadClassList()
})

onUnmounted(() => {
  chart?.dispose()
})
</script>

<style scoped>
.class-analysis {
  padding: 20px;
}
</style>
