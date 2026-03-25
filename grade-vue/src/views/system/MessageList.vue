<template>
  <div class="page">
    <h2 class="page-title">消息管理</h2>
    
    <el-card>
      <el-form inline>
        <el-form-item label="接收者ID">
          <el-input v-model="query.receiverId" placeholder="接收者ID" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="query.isRead" placeholder="全部" clearable>
            <el-option label="未读" :value="0" />
            <el-option label="已读" :value="1" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData"><el-icon><Search /></el-icon> 查询</el-button>
        </el-form-item>
      </el-form>
      
      <el-table :data="tableData" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="receiverId" label="接收者ID" width="100" />
        <el-table-column prop="receiverType" label="接收者类型" width="110" />
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="content" label="内容" show-overflow-tooltip />
        <el-table-column label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.isRead === 0 ? 'warning' : 'success'" size="small">
              {{ row.isRead === 0 ? '未读' : '已读' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发送时间" width="170" />
        <el-table-column label="操作" width="140" fixed="right">
          <template #default="{ row }">
            <el-button type="success" size="small" @click="handleRead(row)" v-if="row.isRead === 0">标记已读</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <el-pagination
        v-model:current-page="query.pageNum"
        v-model:page-size="query.pageSize"
        :total="total"
        layout="total, prev, pager, next"
        style="margin-top:16px"
        @current-change="loadData"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMessagePage, markMessageRead, deleteMessage } from '@/api/notice'

const query = reactive({ pageNum: 1, pageSize: 10, receiverId: null, isRead: null })
const tableData = ref([])
const total = ref(0)

const loadData = async () => {
  try {
    const res = await getMessagePage(query)
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (e) { /* handled */ }
}

const handleRead = async (row) => {
  await markMessageRead(row.id)
  ElMessage.success('已标记为已读')
  loadData()
}

const handleDelete = async (row) => {
  await ElMessageBox.confirm('确认删除该消息？', '提示', { type: 'warning' })
  await deleteMessage(row.id)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(() => loadData())
</script>

<style scoped>
.page-title { font-size: 20px; font-weight: 600; color: #333; margin-bottom: 16px; }
</style>
