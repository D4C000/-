<template>
  <div class="seat-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>座位管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增座位
          </el-button>
        </div>
      </template>
      
      <!-- 搜索栏 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="全部" clearable style="width: 150px">
            <el-option label="空闲" value="IDLE" />
            <el-option label="占用" value="OCCUPIED" />
            <el-option label="故障" value="FAULT" />
            <el-option label="离线" value="OFFLINE" />
          </el-select>
        </el-form-item>
        <el-form-item label="区域">
          <el-input
            v-model="searchForm.area"
            placeholder="请输入区域"
            clearable
            style="width: 150px"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon>
            搜索
          </el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
      
      <!-- 表格 -->
      <el-table :data="tableData" v-loading="loading" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="seatNumber" label="座位编号" width="120" />
        <el-table-column prop="area" label="区域" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="pricePerHour" label="每小时价格" width="120">
          <template #default="{ row }">
            ¥{{ row.pricePerHour }}/小时
          </template>
        </el-table-column>
        <el-table-column prop="currentMemberName" label="当前用户" width="120">
          <template #default="{ row }">
            {{ row.currentMemberName || '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="duration" label="使用时长" width="100">
          <template #default="{ row }">
            {{ row.duration ? `${row.duration}分钟` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="isOnline" label="在线状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.isOnline ? 'success' : 'danger'">
              {{ row.isOnline ? '在线' : '离线' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="350" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" size="small" @click="handleDetail(row.id)">
              详情
            </el-button>
            <el-button link type="primary" size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button link type="success" size="small" @click="handleStartSession(row)" v-if="row.status === 'IDLE'">
              上机
            </el-button>
            <el-dropdown @command="(cmd) => handleAction(cmd, row)">
              <el-button link type="primary" size="small">
                更多<el-icon class="el-icon--right"><arrow-down /></el-icon>
              </el-button>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="powerOn" v-if="row.status === 'IDLE' || row.status === 'OFFLINE'">
                    开机
                  </el-dropdown-item>
                  <el-dropdown-item command="powerOff" v-if="row.status !== 'OFFLINE'">
                    关机
                  </el-dropdown-item>
                  <el-dropdown-item command="forceStop" v-if="row.status === 'OCCUPIED'" divided>
                    强制下机
                  </el-dropdown-item>
                  <el-dropdown-item command="setFault" v-if="row.status !== 'FAULT'">
                    设为故障
                  </el-dropdown-item>
                  <el-dropdown-item command="repair" v-if="row.status === 'FAULT'">
                    修复
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
        </el-table-column>
      </el-table>
      
      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </el-card>
    
    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="600px"
      @close="handleDialogClose"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="座位编号" prop="seatNumber">
          <el-input v-model="formData.seatNumber" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="区域" prop="area">
          <el-input v-model="formData.area" />
        </el-form-item>
        <el-form-item label="每小时价格" prop="pricePerHour">
          <el-input-number v-model="formData.pricePerHour" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="状态" prop="status" v-if="isEdit">
          <el-select v-model="formData.status" style="width: 100%">
            <el-option label="空闲" value="IDLE" />
            <el-option label="故障" value="FAULT" />
            <el-option label="离线" value="OFFLINE" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="formData.description" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 故障原因对话框 -->
    <el-dialog v-model="faultDialogVisible" title="设置故障" width="500px">
      <el-form :model="faultForm" :rules="faultRules" ref="faultFormRef" label-width="100px">
        <el-form-item label="故障原因" prop="faultReason">
          <el-input v-model="faultForm.faultReason" type="textarea" :rows="4" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="faultDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleFaultSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <!-- 上机订单对话框 -->
    <el-dialog
      v-model="startSessionDialogVisible"
      title="创建上机订单"
      width="500px"
      @close="handleStartSessionDialogClose"
    >
      <el-form
        ref="startSessionFormRef"
        :model="startSessionForm"
        :rules="startSessionRules"
        label-width="100px"
      >
        <el-form-item label="座位信息">
          <div style="color: #606266; font-size: 14px;">
            <div>座位编号：{{ currentSeat?.seatNumber }}</div>
            <div>区域：{{ currentSeat?.area }}</div>
            <div>每小时价格：<span style="color: #409EFF; font-weight: bold;">¥{{ currentSeat?.pricePerHour }}/小时</span></div>
          </div>
        </el-form-item>
        <el-form-item label="会员ID" prop="memberId">
          <el-input
            v-model="startSessionForm.memberId"
            placeholder="请输入会员ID"
            @blur="handleStartSessionMemberIdBlur"
          />
        </el-form-item>
        <el-form-item label="会员信息" v-if="startSessionMemberInfo">
          <div style="color: #606266; font-size: 14px;">
            <div>用户名：{{ startSessionMemberInfo.username }}</div>
            <div>手机号：{{ startSessionMemberInfo.phone }}</div>
            <div>当前余额：<span style="color: #409EFF; font-weight: bold;">¥{{ startSessionMemberInfo.balance }}</span></div>
          </div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="startSessionDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleStartSessionSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search, ArrowDown } from '@element-plus/icons-vue'
import {
  getSeatList,
  createSeat,
  updateSeat,
  updateSeatStatus,
  powerOnSeat,
  powerOffSeat,
  forceStopSeat,
  startSession
} from '@/api/seat'
import { getMemberDetail } from '@/api/member'

const router = useRouter()

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增座位')
const isEdit = ref(false)
const formRef = ref(null)
const faultDialogVisible = ref(false)
const faultFormRef = ref(null)
const currentSeatId = ref(null)
const startSessionDialogVisible = ref(false)
const startSessionFormRef = ref(null)
const currentSeat = ref(null)
const startSessionMemberInfo = ref(null)

const startSessionForm = reactive({
  memberId: ''
})

const startSessionRules = {
  memberId: [{ required: true, message: '请输入会员ID', trigger: 'blur' }]
}

const searchForm = reactive({
  status: '',
  area: ''
})

const pagination = reactive({
  page: 1,
  size: 20,
  total: 0
})

const formData = reactive({
  seatNumber: '',
  area: '',
  pricePerHour: 5.00,
  status: 'IDLE',
  description: ''
})

const faultForm = reactive({
  faultReason: ''
})

const formRules = {
  seatNumber: [{ required: true, message: '请输入座位编号', trigger: 'blur' }],
  area: [{ required: true, message: '请输入区域', trigger: 'blur' }],
  pricePerHour: [{ required: true, message: '请输入每小时价格', trigger: 'blur' }]
}

const faultRules = {
  faultReason: [{ required: true, message: '请输入故障原因', trigger: 'blur' }]
}

const fetchData = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.page,
      size: pagination.size,
      status: searchForm.status || undefined,
      area: searchForm.area || undefined
    }
    const res = await getSeatList(params)
    if (res.code === 200) {
      tableData.value = res.data.list
      pagination.total = res.data.total
    }
  } catch (error) {
    console.error('获取座位列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.page = 1
  fetchData()
}

const handleReset = () => {
  searchForm.status = ''
  searchForm.area = ''
  handleSearch()
}

const handleAdd = () => {
  dialogTitle.value = '新增座位'
  isEdit.value = false
  resetForm()
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑座位'
  isEdit.value = true
  Object.assign(formData, {
    seatNumber: row.seatNumber,
    area: row.area,
    pricePerHour: row.pricePerHour,
    status: row.status,
    description: row.description || ''
  })
  formData.id = row.id
  dialogVisible.value = true
}

const handleDetail = (id) => {
  router.push(`/seats/${id}`)
}

const handleStartSession = (row) => {
  currentSeat.value = row
  startSessionForm.memberId = ''
  startSessionMemberInfo.value = null
  startSessionDialogVisible.value = true
}

const handleStartSessionMemberIdBlur = async () => {
  if (!startSessionForm.memberId) {
    startSessionMemberInfo.value = null
    return
  }
  
  try {
    const res = await getMemberDetail(startSessionForm.memberId)
    if (res.code === 200) {
      startSessionMemberInfo.value = res.data
    } else {
      startSessionMemberInfo.value = null
      ElMessage.warning('会员不存在')
    }
  } catch (error) {
    startSessionMemberInfo.value = null
    if (error.response?.status !== 404) {
      ElMessage.error('查询会员信息失败')
    }
  }
}

const handleStartSessionSubmit = async () => {
  if (!startSessionFormRef.value) return
  
  await startSessionFormRef.value.validate(async (valid) => {
    if (valid) {
      if (!currentSeat.value) {
        ElMessage.error('座位信息丢失')
        return
      }
      
      try {
        const res = await startSession({
          seatId: currentSeat.value.id,
          memberId: Number(startSessionForm.memberId)
        })
        
        if (res.code === 200) {
          ElMessage.success('上机成功')
          startSessionDialogVisible.value = false
          resetStartSessionForm()
          fetchData() // 刷新列表
        }
      } catch (error) {
        console.error('上机失败:', error)
        ElMessage.error(error.response?.data?.message || '上机失败')
      }
    }
  })
}

const handleStartSessionDialogClose = () => {
  resetStartSessionForm()
}

const resetStartSessionForm = () => {
  startSessionForm.memberId = ''
  startSessionMemberInfo.value = null
  currentSeat.value = null
  startSessionFormRef.value?.resetFields()
}

const handleAction = async (command, row) => {
  currentSeatId.value = row.id
  
  if (command === 'powerOn') {
    try {
      await powerOnSeat(row.id)
      ElMessage.success('开机指令已发送')
      fetchData()
    } catch (error) {
      console.error('开机失败:', error)
    }
  } else if (command === 'powerOff') {
    try {
      await ElMessageBox.confirm('确定要关机吗？如果座位正在使用，会先结算费用。', '提示', {
        type: 'warning'
      })
      await powerOffSeat(row.id)
      ElMessage.success('关机指令已发送')
      fetchData()
    } catch (error) {
      if (error !== 'cancel') {
        console.error('关机失败:', error)
      }
    }
  } else if (command === 'forceStop') {
    try {
      await ElMessageBox.confirm('确定要强制下机吗？', '提示', {
        type: 'warning'
      })
      await forceStopSeat(row.id, { reason: '管理员强制下机' })
      ElMessage.success('强制下机成功')
      fetchData()
    } catch (error) {
      if (error !== 'cancel') {
        console.error('强制下机失败:', error)
      }
    }
  } else if (command === 'setFault') {
    faultForm.faultReason = ''
    faultDialogVisible.value = true
  } else if (command === 'repair') {
    try {
      await updateSeatStatus(row.id, { status: 'IDLE' })
      ElMessage.success('修复成功')
      fetchData()
    } catch (error) {
      console.error('修复失败:', error)
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          const { id, ...data } = formData
          await updateSeat(id, data)
          ElMessage.success('更新成功')
        } else {
          await createSeat(formData)
          ElMessage.success('创建成功')
        }
        dialogVisible.value = false
        fetchData()
      } catch (error) {
        console.error('操作失败:', error)
      }
    }
  })
}

const handleFaultSubmit = async () => {
  if (!faultFormRef.value) return
  
  await faultFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await updateSeatStatus(currentSeatId.value, {
          status: 'FAULT',
          faultReason: faultForm.faultReason
        })
        ElMessage.success('设置故障成功')
        faultDialogVisible.value = false
        fetchData()
      } catch (error) {
        console.error('设置故障失败:', error)
      }
    }
  })
}

const handleDialogClose = () => {
  resetForm()
}

const resetForm = () => {
  Object.assign(formData, {
    seatNumber: '',
    area: '',
    pricePerHour: 5.00,
    status: 'IDLE',
    description: ''
  })
  formRef.value?.resetFields()
}

const handleSizeChange = () => {
  fetchData()
}

const handlePageChange = () => {
  fetchData()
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

onMounted(() => {
  fetchData()
})
</script>

<style lang="scss" scoped>
.seat-list {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
  
  .search-form {
    margin-bottom: 20px;
  }
  
  .pagination {
    margin-top: 20px;
    display: flex;
    justify-content: flex-end;
  }
}
</style>

