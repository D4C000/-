<template>
  <div class="recharge-list">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>充值管理</span>
          <el-button type="primary" @click="handleAddRecharge">
            <el-icon><Plus /></el-icon>
            添加充值
          </el-button>
        </div>
      </template>
      
      <!-- 搜索栏 -->
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="会员ID">
          <el-input
            v-model="searchForm.memberId"
            placeholder="请输入会员ID"
            clearable
            style="width: 150px"
          />
        </el-form-item>
        <el-form-item label="支付方式">
          <el-select v-model="searchForm.paymentMethod" placeholder="全部" clearable style="width: 150px">
            <el-option label="现金" value="CASH" />
            <el-option label="支付宝" value="ALIPAY" />
            <el-option label="微信" value="WECHAT" />
            <el-option label="银行卡" value="BANK" />
          </el-select>
        </el-form-item>
        <el-form-item label="时间范围">
          <el-date-picker
            v-model="dateRange"
            type="datetimerange"
            range-separator="至"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
            format="YYYY-MM-DD HH:mm:ss"
            value-format="YYYY-MM-DD HH:mm:ss"
            @change="handleDateChange"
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
        <el-table-column prop="memberId" label="会员ID" width="100" />
        <el-table-column prop="memberName" label="会员名" width="120" />
        <el-table-column prop="amount" label="充值金额" width="120">
          <template #default="{ row }">
            <span style="color: #67C23A; font-weight: bold;">¥{{ row.amount }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="balanceBefore" label="充值前余额" width="120">
          <template #default="{ row }">
            ¥{{ row.balanceBefore }}
          </template>
        </el-table-column>
        <el-table-column prop="balanceAfter" label="充值后余额" width="120">
          <template #default="{ row }">
            <span style="color: #409EFF; font-weight: bold;">¥{{ row.balanceAfter }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="paymentMethod" label="支付方式" width="100">
          <template #default="{ row }">
            {{ getPaymentMethodText(row.paymentMethod) }}
          </template>
        </el-table-column>
        <el-table-column prop="operator" label="操作员" width="120" />
        <el-table-column prop="remark" label="备注" min-width="150" show-overflow-tooltip />
        <el-table-column prop="createTime" label="充值时间" width="180" />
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
    
    <!-- 添加充值对话框 -->
    <el-dialog
      v-model="rechargeDialogVisible"
      title="添加充值"
      width="500px"
      @close="handleRechargeDialogClose"
    >
      <el-form
        ref="rechargeFormRef"
        :model="rechargeForm"
        :rules="rechargeRules"
        label-width="100px"
      >
        <el-form-item label="会员ID" prop="memberId">
          <el-input
            v-model="rechargeForm.memberId"
            placeholder="请输入会员ID"
            @blur="handleMemberIdBlur"
          />
        </el-form-item>
        <el-form-item label="会员信息" v-if="memberInfo">
          <div style="color: #606266; font-size: 14px;">
            <div>用户名：{{ memberInfo.username }}</div>
            <div>手机号：{{ memberInfo.phone }}</div>
            <div>当前余额：<span style="color: #409EFF; font-weight: bold;">¥{{ memberInfo.balance }}</span></div>
          </div>
        </el-form-item>
        <el-form-item label="充值金额" prop="amount">
          <el-input-number
            v-model="rechargeForm.amount"
            :min="0.01"
            :precision="2"
            :step="10"
            placeholder="请输入充值金额"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="支付方式" prop="paymentMethod">
          <el-select v-model="rechargeForm.paymentMethod" placeholder="请选择支付方式" style="width: 100%">
            <el-option label="现金" value="CASH" />
            <el-option label="支付宝" value="ALIPAY" />
            <el-option label="微信" value="WECHAT" />
            <el-option label="银行卡" value="BANK" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注">
          <el-input
            v-model="rechargeForm.remark"
            type="textarea"
            :rows="3"
            placeholder="请输入备注（可选）"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="rechargeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleRechargeSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Search, Plus } from '@element-plus/icons-vue'
import { getRechargeRecords, rechargeMember } from '@/api/recharge'
import { getMemberDetail } from '@/api/member'

const loading = ref(false)
const tableData = ref([])
const dateRange = ref([])
const rechargeDialogVisible = ref(false)
const rechargeFormRef = ref(null)
const memberInfo = ref(null)

const rechargeForm = reactive({
  memberId: '',
  amount: null,
  paymentMethod: '',
  remark: ''
})

const rechargeRules = {
  memberId: [{ required: true, message: '请输入会员ID', trigger: 'blur' }],
  amount: [
    { required: true, message: '请输入充值金额', trigger: 'blur' },
    { type: 'number', min: 0.01, message: '充值金额必须大于0', trigger: 'blur' }
  ],
  paymentMethod: [{ required: true, message: '请选择支付方式', trigger: 'change' }]
}

const searchForm = reactive({
  memberId: '',
  paymentMethod: '',
  startTime: '',
  endTime: ''
})

const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

const fetchData = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.page,
      size: pagination.size,
      memberId: searchForm.memberId || undefined,
      paymentMethod: searchForm.paymentMethod || undefined,
      startTime: searchForm.startTime || undefined,
      endTime: searchForm.endTime || undefined
    }
    const res = await getRechargeRecords(params)
    if (res.code === 200) {
      tableData.value = res.data.list
      pagination.total = res.data.total
    }
  } catch (error) {
    console.error('获取充值记录失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.page = 1
  fetchData()
}

const handleReset = () => {
  searchForm.memberId = ''
  searchForm.paymentMethod = ''
  searchForm.startTime = ''
  searchForm.endTime = ''
  dateRange.value = []
  handleSearch()
}

const handleDateChange = (dates) => {
  if (dates && dates.length === 2) {
    searchForm.startTime = dates[0]
    searchForm.endTime = dates[1]
  } else {
    searchForm.startTime = ''
    searchForm.endTime = ''
  }
}

const handleSizeChange = () => {
  fetchData()
}

const handlePageChange = () => {
  fetchData()
}

const getPaymentMethodText = (method) => {
  const textMap = {
    CASH: '现金',
    ALIPAY: '支付宝',
    WECHAT: '微信',
    BANK: '银行卡'
  }
  return textMap[method] || method
}

const handleAddRecharge = () => {
  rechargeDialogVisible.value = true
  resetRechargeForm()
}

const handleMemberIdBlur = async () => {
  if (!rechargeForm.memberId) {
    memberInfo.value = null
    return
  }
  
  try {
    const res = await getMemberDetail(rechargeForm.memberId)
    if (res.code === 200) {
      memberInfo.value = res.data
    } else {
      memberInfo.value = null
      ElMessage.warning('会员不存在')
    }
  } catch (error) {
    memberInfo.value = null
    if (error.response?.status !== 404) {
      ElMessage.error('查询会员信息失败')
    }
  }
}

const handleRechargeSubmit = async () => {
  if (!rechargeFormRef.value) return
  
  await rechargeFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const res = await rechargeMember({
          memberId: Number(rechargeForm.memberId),
          amount: rechargeForm.amount,
          paymentMethod: rechargeForm.paymentMethod,
          remark: rechargeForm.remark || undefined
        })
        
        if (res.code === 200) {
          ElMessage.success('充值成功')
          rechargeDialogVisible.value = false
          resetRechargeForm()
          fetchData() // 刷新列表
        }
      } catch (error) {
        console.error('充值失败:', error)
        ElMessage.error(error.response?.data?.message || '充值失败')
      }
    }
  })
}

const handleRechargeDialogClose = () => {
  resetRechargeForm()
}

const resetRechargeForm = () => {
  rechargeForm.memberId = ''
  rechargeForm.amount = null
  rechargeForm.paymentMethod = ''
  rechargeForm.remark = ''
  memberInfo.value = null
  rechargeFormRef.value?.resetFields()
}

onMounted(() => {
  fetchData()
})
</script>

<style lang="scss" scoped>
.recharge-list {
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

