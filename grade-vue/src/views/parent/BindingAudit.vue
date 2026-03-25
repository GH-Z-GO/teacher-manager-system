<template>
  <div class="binding-audit">
    <el-card>
      <template #header>
        <span>绑定审核</span>
      </template>

      <el-table :data="tableData" stripe border>
        <el-table-column prop="studentName" label="学生姓名" />
        <el-table-column prop="studentNo" label="学号" />
        <el-table-column prop="parentId" label="家长ID" />
        <el-table-column prop="status" label="状态">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="申请时间" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <template v-if="row.status === 'pending'">
              <el-button type="success" size="small" @click="handleAudit(row, 'approved')">
                通过
              </el-button>
              <el-button type="danger" size="small" @click="handleAudit(row, 'rejected')">
                拒绝
              </el-button>
            </template>
            <span v-else>-</span>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBindingList, auditBinding } from '../../api/parent'

const tableData = ref([])

const loadData = async () => {
  try {
    const res = await getBindingList()
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  }
}

const handleAudit = (row, status) => {
  const action = status === 'approved' ? '通过' : '拒绝'
  ElMessageBox.confirm(`确定${action}该绑定申请吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const user = JSON.parse(localStorage.getItem('user') || '{}')
      await auditBinding(row.id, status, user.id)
      ElMessage.success(`${action}成功`)
      loadData()
    } catch (error) {
      console.error(error)
    }
  }).catch(() => {})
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
  loadData()
})
</script>

<style scoped>
.binding-audit {
  padding: 20px;
}
</style>
