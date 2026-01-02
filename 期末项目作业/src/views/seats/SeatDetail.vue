<template>
  <div class="seat-detail">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <el-button @click="$router.back()">
            <el-icon><ArrowLeft /></el-icon>
            返回
          </el-button>
          <span>座位详情</span>
          <div>
            <el-button
              type="primary"
              v-if="seatInfo && (seatInfo.status === 'IDLE' || seatInfo.status === 'OFFLINE')"
              @click="handlePowerOn"
            >
              <el-icon><VideoPlay /></el-icon>
              开机
            </el-button>
            <el-button
              type="warning"
              v-if="seatInfo && seatInfo.status !== 'OFFLINE'"
              @click="handlePowerOff"
            >
              <el-icon><VideoPause /></el-icon>
              关机
            </el-button>
            <el-button
              type="danger"
              v-if="seatInfo && seatInfo.status === 'OCCUPIED'"
              @click="handleForceStop"
            >
              <el-icon><SwitchButton /></el-icon>
              强制下机
            </el-button>
          </div>
        </div>
      </template>
      
      <el-descriptions :column="2" border v-if="seatInfo">
        <el-descriptions-item label="座位ID">{{ seatInfo.id }}</el-descriptions-item>
        <el-descriptions-item label="座位编号">{{ seatInfo.seatNumber }}</el-descriptions-item>
        <el-descriptions-item label="区域">{{ seatInfo.area }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusType(seatInfo.status)">
            {{ getStatusText(seatInfo.status) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="每小时价格">
          <span style="color: #E6A23C; font-weight: bold;">¥{{ seatInfo.pricePerHour }}/小时</span>
        </el-descriptions-item>
        <el-descriptions-item label="在线状态">
          <el-tag :type="seatInfo.isOnline ? 'success' : 'danger'">
            {{ seatInfo.isOnline ? '在线' : '离线' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="当前用户" v-if="seatInfo.currentMemberId">
          {{ seatInfo.currentMemberName }} (ID: {{ seatInfo.currentMemberId }})
        </el-descriptions-item>
        <el-descriptions-item label="开始时间" v-if="seatInfo.startTime">
          {{ seatInfo.startTime }}
        </el-descriptions-item>
        <el-descriptions-item label="使用时长" v-if="seatInfo.duration">
          {{ seatInfo.duration }}分钟
        </el-descriptions-item>
        <el-descriptions-item label="预计费用" v-if="seatInfo.estimatedCost">
          <span style="color: #F56C6C; font-weight: bold;">¥{{ seatInfo.estimatedCost }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="故障原因" v-if="seatInfo.faultReason" :span="2">
          {{ seatInfo.faultReason }}
        </el-descriptions-item>
        <el-descriptions-item label="描述" v-if="seatInfo.description" :span="2">
          {{ seatInfo.description }}
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ seatInfo.createTime }}</el-descriptions-item>
        <el-descriptions-item label="更新时间">{{ seatInfo.lastUpdateTime }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
    
    <!-- 上机记录 -->
    <el-card style="margin-top: 20px;">
      <template #header>
        <span>上机记录</span>
      </template>
      
      <el-table :data="sessionData" v-loading="sessionLoading" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="memberName" label="会员名" width="120" />
        <el-table-column prop="startTime" label="开始时间" width="180" />
        <el-table-column prop="endTime" label="结束时间" width="180" />
        <el-table-column prop="duration" label="时长" width="100">
          <template #default="{ row }">
            {{ row.duration }}分钟
          </template>
        </el-table-column>
        <el-table-column prop="cost" label="费用" width="120">
          <template #default="{ row }">
            <span style="color: #F56C6C; font-weight: bold;">¥{{ row.cost }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'COMPLETED' ? 'success' : 'warning'">
              {{ row.status === 'COMPLETED' ? '已完成' : '进行中' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="stopType" label="下机类型" width="120">
          <template #default="{ row }">
            {{ getStopTypeText(row.stopType) }}
          </template>
        </el-table-column>
      </el-table>
      
      <div class="pagination">
        <el-pagination
          v-model:current-page="sessionPagination.page"
          v-model:page-size="sessionPagination.size"
          :total="sessionPagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSessionSizeChange"
          @current-change="handleSessionPageChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ArrowLeft, VideoPlay, VideoPause, SwitchButton } from '@element-plus/icons-vue'
import {
  getSeatDetail,
  powerOnSeat,
  powerOffSeat,
  forceStopSeat
} from '@/api/seat'
import { getSeatSessions } from '@/api/seat'

const route = useRoute()

const loading = ref(false)
const seatInfo = ref(null)
const sessionLoading = ref(false)
const sessionData = ref([])

const sessionPagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getSeatDetail(route.params.id)
    if (res.code === 200) {
      seatInfo.value = res.data
    }
  } catch (error) {
    console.error('获取座位详情失败:', error)
  } finally {
    loading.value = false
  }
}

const fetchSessions = async () => {
  sessionLoading.value = true
  try {
    const params = {
      page: sessionPagination.page,
      size: sessionPagination.size,
      seatId: route.params.id
    }
    const res = await getSeatSessions(params)
    if (res.code === 200) {
      sessionData.value = res.data.list
      sessionPagination.total = res.data.total
    }
  } catch (error) {
    console.error('获取上机记录失败:', error)
  } finally {
    sessionLoading.value = false
  }
}

const handlePowerOn = async () => {
  try {
    await powerOnSeat(route.params.id)
    ElMessage.success('开机指令已发送')
    fetchData()
  } catch (error) {
    console.error('开机失败:', error)
  }
}

const handlePowerOff = async () => {
  try {
    await ElMessageBox.confirm('确定要关机吗？如果座位正在使用，会先结算费用。', '提示', {
      type: 'warning'
    })
    await powerOffSeat(route.params.id)
    ElMessage.success('关机指令已发送')
    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('关机失败:', error)
    }
  }
}

const handleForceStop = async () => {
  try {
    await ElMessageBox.confirm('确定要强制下机吗？', '提示', {
      type: 'warning'
    })
    await forceStopSeat(route.params.id, { reason: '管理员强制下机' })
    ElMessage.success('强制下机成功')
    fetchData()
    fetchSessions()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('强制下机失败:', error)
    }
  }
}

const handleSessionSizeChange = () => {
  fetchSessions()
}

const handleSessionPageChange = () => {
  fetchSessions()
}

const getStatusType = (status) => {
  const typeMap = {
    IDLE: 'success',
    OCCUPIED: 'warning',
    FAULT: 'danger',
    OFFLINE: 'info'
  }
  return typeMap[status] || ''
}

const getStatusText = (status) => {
  const textMap = {
    IDLE: '空闲',
    OCCUPIED: '占用',
    FAULT: '故障',
    OFFLINE: '离线'
  }
  return textMap[status] || status
}

const getStopTypeText = (type) => {
  const textMap = {
    NORMAL: '正常',
    FORCE: '强制',
    AUTO: '自动'
  }
  return textMap[type] || type || '-'
}

onMounted(() => {
  fetchData()
  fetchSessions()
})
</script>

<style lang="scss" scoped>
.seat-detail {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
  
  .pagination {
    margin-top: 20px;
    display: flex;
    justify-content: flex-end;
  }
}
</style>

