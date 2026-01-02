<template>
  <div class="member-detail">
    <el-card v-loading="loading">
      <template #header>
        <div class="card-header">
          <el-button @click="$router.back()">
            <el-icon><ArrowLeft /></el-icon>
            返回
          </el-button>
          <span>会员详情</span>
          <el-button type="primary" @click="handleRecharge">
            <el-icon><Wallet /></el-icon>
            充值
          </el-button>
        </div>
      </template>
      
      <el-descriptions :column="2" border v-if="memberInfo">
        <el-descriptions-item label="会员ID">{{ memberInfo.id }}</el-descriptions-item>
        <el-descriptions-item label="用户名">{{ memberInfo.username }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ memberInfo.phone }}</el-descriptions-item>
        <el-descriptions-item label="真实姓名">{{ memberInfo.realName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="身份证号">{{ memberInfo.idCard || '-' }}</el-descriptions-item>
        <el-descriptions-item label="余额">
          <span style="color: #E6A23C; font-weight: bold;">¥{{ memberInfo.balance }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusType(memberInfo.status)">
            {{ getStatusText(memberInfo.status) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="注册时间">{{ memberInfo.registerTime }}</el-descriptions-item>
        <el-descriptions-item label="最后登录">{{ memberInfo.lastLoginTime || '-' }}</el-descriptions-item>
        <el-descriptions-item label="累计充值">
          <span style="color: #67C23A;">¥{{ memberInfo.totalRecharge || '0.00' }}</span>
        </el-descriptions-item>
        <el-descriptions-item label="累计消费">
          <span style="color: #F56C6C;">¥{{ memberInfo.totalConsume || '0.00' }}</span>
        </el-descriptions-item>
      </el-descriptions>
    </el-card>
    
    <!-- 充值对话框 -->
    <el-dialog v-model="rechargeVisible" title="会员充值" width="500px">
      <el-form :model="rechargeForm" :rules="rechargeRules" ref="rechargeFormRef" label-width="100px">
        <el-form-item label="会员" prop="memberId">
          <el-input :value="memberInfo?.username" disabled />
        </el-form-item>
        <el-form-item label="充值金额" prop="amount">
          <el-input-number
            v-model="rechargeForm.amount"
            :min="0.01"
            :precision="2"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="支付方式" prop="paymentMethod">
          <el-select v-model="rechargeForm.paymentMethod" style="width: 100%">
            <el-option label="现金" value="CASH" />
            <el-option label="支付宝" value="ALIPAY" />
            <el-option label="微信" value="WECHAT" />
            <el-option label="银行卡" value="BANK" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="rechargeForm.remark" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="rechargeVisible = false">取消</el-button>
        <el-button type="primary" @click="handleRechargeSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft, Wallet } from '@element-plus/icons-vue'
import { getMemberDetail } from '@/api/member'
import { rechargeMember } from '@/api/recharge'

const route = useRoute()

const loading = ref(false)
const memberInfo = ref(null)
const rechargeVisible = ref(false)
const rechargeFormRef = ref(null)

const rechargeForm = reactive({
  memberId: null,
  amount: 0,
  paymentMethod: 'CASH',
  remark: ''
})

const rechargeRules = {
  amount: [{ required: true, message: '请输入充值金额', trigger: 'blur' }],
  paymentMethod: [{ required: true, message: '请选择支付方式', trigger: 'change' }]
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getMemberDetail(route.params.id)
    if (res.code === 200) {
      memberInfo.value = res.data
    }
  } catch (error) {
    console.error('获取会员详情失败:', error)
  } finally {
    loading.value = false
  }
}

const handleRecharge = () => {
  rechargeForm.memberId = memberInfo.value.id
  rechargeForm.amount = 0
  rechargeForm.paymentMethod = 'CASH'
  rechargeForm.remark = ''
  rechargeVisible.value = true
}

const handleRechargeSubmit = async () => {
  if (!rechargeFormRef.value) return
  
  await rechargeFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await rechargeMember(rechargeForm)
        ElMessage.success('充值成功')
        rechargeVisible.value = false
        fetchData()
      } catch (error) {
        console.error('充值失败:', error)
      }
    }
  })
}

const getStatusType = (status) => {
  const typeMap = {
    ACTIVE: 'success',
    FROZEN: 'warning',
    DELETED: 'danger'
  }
  return typeMap[status] || ''
}

const getStatusText = (status) => {
  const textMap = {
    ACTIVE: '正常',
    FROZEN: '冻结',
    DELETED: '已删除'
  }
  return textMap[status] || status
}

onMounted(() => {
  fetchData()
})
</script>

<style lang="scss" scoped>
.member-detail {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
}
</style>

