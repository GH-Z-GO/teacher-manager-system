<template>
  <div class="dashboard">
    <h2 class="page-title">首页概览</h2>

    <el-row :gutter="20" class="stat-row">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <el-icon class="stat-icon" style="color: #409EFF;"><User /></el-icon>
            <div class="stat-info">
              <div class="stat-value">{{ stats.totalStudents }}</div>
              <div class="stat-label">学生总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <el-icon class="stat-icon" style="color: #67C23A;"><School /></el-icon>
            <div class="stat-info">
              <div class="stat-value">{{ stats.totalClasses }}</div>
              <div class="stat-label">班级数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <el-icon class="stat-icon" style="color: #E6A23C;"><Book /></el-icon>
            <div class="stat-info">
              <div class="stat-value">{{ stats.totalSubjects }}</div>
              <div class="stat-label">科目数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <el-icon class="stat-icon" style="color: #F56C6C;"><Document /></el-icon>
            <div class="stat-info">
              <div class="stat-value">{{ stats.totalExams }}</div>
              <div class="stat-label">考试场次</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>成绩分布</span>
          </template>
          <div ref="pieChartRef" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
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
import { getDataScreen } from '../api/analysis'
import request from '../utils/request'

const pieChartRef = ref()
const barChartRef = ref()
let pieChart = null
let barChart = null

const stats = reactive({
  totalStudents: 0,
  totalClasses: 0,
  totalSubjects: 0,
  totalExams: 0
})

const loadData = async () => {
  try {
    const res = await getDataScreen()
    const data = res.data
    
    stats.totalStudents = data.totalStudents || 0
    stats.totalClasses = data.totalClasses || 0
    stats.totalSubjects = data.totalSubjects || 0
    stats.totalExams = data.totalExams || 0
    
    initPieChart(data.scoreDistribution)
    initBarChart(data.subjectAverages)
  } catch (error) {
    console.error(error)
  }
}

const initPieChart = (distribution) => {
  if (!pieChartRef.value) return
  pieChart = echarts.init(pieChartRef.value)
  
  const chartData = distribution ? Object.entries(distribution).map(([name, value]) => ({
    name, value
  })) : []
  
  pieChart.setOption({
    tooltip: {
      trigger: 'item',
      formatter: '{b}: {c} ({d}%)'
    },
    legend: {
      bottom: 10,
      left: 'center'
    },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      label: {
        show: false
      },
      emphasis: {
        label: {
          show: true,
          fontSize: 14
        }
      },
      data: chartData
    }]
  })
}

const initBarChart = (subjectAverages) => {
  if (!barChartRef.value) return
  barChart = echarts.init(barChartRef.value)
  
  const chartData = subjectAverages || []
  
  barChart.setOption({
    tooltip: {
      trigger: 'axis'
    },
    xAxis: {
      type: 'category',
      data: chartData.map(item => item.subjectName)
    },
    yAxis: {
      type: 'value',
      min: 0,
      max: 100
    },
    series: [{
      type: 'bar',
      data: chartData.map(item => item.average),
      itemStyle: {
        color: '#409EFF'
      }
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
.dashboard {
  padding: 20px;
}

.page-title {
  margin-bottom: 20px;
  color: #333;
}

.stat-row {
  margin-bottom: 20px;
}

.stat-card {
  cursor: pointer;
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  font-size: 48px;
  margin-right: 20px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
}

.stat-label {
  font-size: 14px;
  color: #999;
  margin-top: 5px;
}

.chart-row {
  margin-top: 20px;
}
</style>
