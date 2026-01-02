<template>
  <div class="consumption-list">
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>消费管理</span>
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
            <el-form-item label="消费类型">
              <el-select v-model="searchForm.type" placeholder="全部" clearable style="width: 150px">
                <el-option label="上机费" value="PC_FEE" />
                <el-option label="点餐" value="ORDER" />
                <el-option label="其他" value="OTHER" />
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
            <el-table-column prop="type" label="消费类型" width="100">
              <template #default="{ row }">
                <el-tag :type="getTypeTagType(row.type)">
                  {{ getTypeText(row.type) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="amount" label="消费金额" width="120">
              <template #default="{ row }">
                <span style="color: #F56C6C; font-weight: bold;">-¥{{ row.amount }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="balanceBefore" label="消费前余额" width="120">
              <template #default="{ row }">
                ¥{{ row.balanceBefore }}
              </template>
            </el-table-column>
            <el-table-column prop="balanceAfter" label="消费后余额" width="120">
              <template #default="{ row }">
                ¥{{ row.balanceAfter }}
              </template>
            </el-table-column>
            <el-table-column prop="description" label="描述" min-width="200" show-overflow-tooltip />
            <el-table-column prop="createTime" label="消费时间" width="180" />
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
      </el-col>
    </el-row>
    
    <!-- 统计卡片 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-label">总消费金额</div>
            <div class="stat-value" style="color: #F56C6C;">
              ¥{{ statistics.totalAmount || '0.00' }}
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-label">上机费用</div>
            <div class="stat-value" style="color: #409EFF;">
              ¥{{ statistics.pcFeeAmount || '0.00' }}
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-label">点餐费用</div>
            <div class="stat-value" style="color: #67C23A;">
              ¥{{ statistics.orderAmount || '0.00' }}
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-label">消费次数</div>
            <div class="stat-value" style="color: #E6A23C;">
              {{ statistics.totalCount || 0 }}
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { getConsumptionRecords, getConsumptionStatistics } from '@/api/consumption'

const loading = ref(false)
const tableData = ref([])
const dateRange = ref([])
const statistics = ref({})

const searchForm = reactive({
  memberId: '',
  type: '',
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
      type: searchForm.type || undefined,
      startTime: searchForm.startTime || undefined,
      endTime: searchForm.endTime || undefined
    }
    const res = await getConsumptionRecords(params)
    if (res.code === 200) {
      tableData.value = res.data.list
      pagination.total = res.data.total
    }
  } catch (error) {
    console.error('获取消费记录失败:', error)
  } finally {
    loading.value = false
  }
}

const fetchStatistics = async () => {
  try {
    const params = {
      startTime: searchForm.startTime || undefined,
      endTime: searchForm.endTime || undefined,
      memberId: searchForm.memberId || undefined
    }
    const res = await getConsumptionStatistics(params)
    if (res.code === 200) {
      statistics.value = res.data
    }
  } catch (error) {
    console.error('获取统计信息失败:', error)
  }
}

const handleSearch = () => {
  pagination.page = 1
  fetchData()
  fetchStatistics()
}

const handleReset = () => {
  searchForm.memberId = ''
  searchForm.type = ''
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

const getTypeText = (type) => {
  const textMap = {
    PC_FEE: '上机费',
    ORDER: '点餐',
    OTHER: '其他'
  }
  return textMap[type] || type
}

const getTypeTagType = (type) => {
  const typeMap = {
    PC_FEE: 'primary',
    ORDER: 'success',
    OTHER: 'info'
  }
  return typeMap[type] || ''
}

onMounted(() => {
  fetchData()
  fetchStatistics()
})
</script>

<style lang="scss" scoped>
.consumption-list {
  .search-form {
    margin-bottom: 20px;
  }
  
  .pagination {
    margin-top: 20px;
    display: flex;
    justify-content: flex-end;
  }
  
  .stat-card {
    .stat-content {
      text-align: center;
      
      .stat-label {
        font-size: 14px;
        color: #909399;
        margin-bottom: 10px;
      }
      
      .stat-value {
        font-size: 24px;
        font-weight: bold;
      }
    }
  }
}
</style>

