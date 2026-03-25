<template>
  <div class="data-screen">
    <h2 class="title">数据大屏</h2>
    
    <el-row :gutter="20" class="stat-row">
      <el-col :span="6">
        <div class="stat-card blue">
          <div class="stat-value">{{ data.totalStudents }}</div>
          <div class="stat-label">学生总数</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card green">
          <div class="stat-value">{{ data.totalClasses }}</div>
          <div class="stat-label">班级数量</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card orange">
          <div class="stat-value">{{ data.totalSubjects }}</div>
          <div class="stat-label">科目数量</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card red">
          <div class="stat-value">{{ data.totalExams }}</div>
          <div class="stat-label">考试场次</div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <el-card class="chart-card">
          <template #header>
            <span>成绩分布</span>
          </template>
          <div ref="pieChartRef" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="chart-card">
          <template #header>
            <span>各科目平均分</span>
          </template>
          <div ref="barChartRef" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import { getDataScreen } from '../../api/analysis'

const data = reactive({
  totalStudents: 0,
  totalClasses: 0,
  totalSubjects: 0,
  totalExams: 0,
  scoreDistribution: {},
  subjectAverages: []
})

const pieChartRef = ref()
const barChartRef = ref()
let pieChart = null
let barChart = null

const loadData = async () => {
  try {
    const res = await getDataScreen()
    Object.assign(data, res.data)
    initCharts()
  } catch (error) {
    console.error(error)
  }
}

const initCharts = () => {
  initPieChart()
  initBarChart()
}

const initPieChart = () => {
  if (!pieChartRef.value) return
  if (pieChart) pieChart.dispose()
  pieChart = echarts.init(pieChartRef.value)
  
  const chartData = Object.entries(data.scoreDistribution).map(([name, value]) => ({
    name,
    value
  }))
  
  pieChart.setOption({
    tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
    legend: { bottom: 10, left: 'center' },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      label: { show: false },
      emphasis: { label: { show: true, fontSize: 14 } },
      data: chartData,
      color: ['#67C23A', '#409EFF', '#E6A23C', '#909399', '#F56C6C']
    }]
  })
}

const initBarChart = () => {
  if (!barChartRef.value) return
  if (barChart) barChart.dispose()
  barChart = echarts.init(barChartRef.value)
  
  barChart.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: data.subjectAverages.map(item => item.subjectName)
    },
    yAxis: { type: 'value', min: 0, max: 100 },
    series: [{
      type: 'bar',
      data: data.subjectAverages.map(item => item.average),
      itemStyle: { color: '#409EFF' },
      barWidth: '50%'
    }]
  })
}

onMounted(() => {
  loadData()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  pieChart?.dispose()
  barChart?.dispose()
})

const handleResize = () => {
  pieChart?.resize()
  barChart?.resize()
}
</script>

<style scoped>
.data-screen {
  padding: 20px;
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
  min-height: calc(100vh - 80px);
  color: #fff;
}

.title {
  text-align: center;
  margin-bottom: 30px;
  font-size: 28px;
}

.stat-row {
  margin-bottom: 20px;
}

.stat-card {
  padding: 30px;
  border-radius: 10px;
  text-align: center;
}

.stat-card.blue { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); }
.stat-card.green { background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%); }
.stat-card.orange { background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%); }
.stat-card.red { background: linear-gradient(135deg, #fa709a 0%, #fee140 100%); }

.stat-value {
  font-size: 42px;
  font-weight: bold;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 16px;
}

.chart-row {
  margin-top: 20px;
}

.chart-card {
  background: rgba(255, 255, 255, 0.95);
}
</style>
