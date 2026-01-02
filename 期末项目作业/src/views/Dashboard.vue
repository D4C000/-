<template>
  <div class="dashboard">
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #409EFF;">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.totalMembers || 0 }}</div>
              <div class="stat-label">总会员数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #67C23A;">
              <el-icon><Monitor /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.totalSeats || 0 }}</div>
              <div class="stat-label">总座位数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #E6A23C;">
              <el-icon><Wallet /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">¥{{ stats.todayRevenue || '0.00' }}</div>
              <div class="stat-label">今日收入</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon" style="background-color: #F56C6C;">
              <el-icon><Connection /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.occupiedSeats || 0 }}</div>
              <div class="stat-label">使用中座位</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card>
          <template #header>
            <span>欢迎使用网吧会员管理系统</span>
          </template>
          <div class="welcome-content">
            <p>系统功能包括：</p>
            <ul>
              <li>会员管理：注册、查询、更新会员信息</li>
              <li>充值管理：会员充值、充值记录查询</li>
              <li>消费管理：消费记录查询、消费统计</li>
              <li>座位管理：座位状态管理、远程开关机、上机记录</li>
            </ul>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { User, Monitor, Wallet, Connection } from '@element-plus/icons-vue'

const stats = ref({
  totalMembers: 0,
  totalSeats: 0,
  todayRevenue: '0.00',
  occupiedSeats: 0
})

onMounted(() => {
  // 这里可以调用统计接口获取数据
  // 暂时使用模拟数据
  stats.value = {
    totalMembers: 120,
    totalSeats: 50,
    todayRevenue: '1250.50',
    occupiedSeats: 15
  }
})
</script>

<style lang="scss" scoped>
.dashboard {
  .stats-row {
    margin-bottom: 20px;
  }
  
  .stat-card {
    .stat-content {
      display: flex;
      align-items: center;
      
      .stat-icon {
        width: 60px;
        height: 60px;
        border-radius: 10px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin-right: 15px;
        
        .el-icon {
          font-size: 30px;
          color: #fff;
        }
      }
      
      .stat-info {
        flex: 1;
        
        .stat-value {
          font-size: 28px;
          font-weight: bold;
          color: #303133;
          margin-bottom: 5px;
        }
        
        .stat-label {
          font-size: 14px;
          color: #909399;
        }
      }
    }
  }
  
  .welcome-content {
    padding: 20px;
    
    p {
      font-size: 16px;
      margin-bottom: 10px;
      color: #303133;
    }
    
    ul {
      margin-left: 20px;
      
      li {
        margin-bottom: 8px;
        color: #606266;
        line-height: 1.8;
      }
    }
  }
}
</style>

