# 快速启动指南

## 前置要求

- Node.js >= 16.0.0
- npm 或 yarn

## 安装步骤

1. **安装依赖**
   ```bash
   npm install
   ```

2. **启动开发服务器**
   ```bash
   npm run dev
   ```

3. **访问应用**
   - 打开浏览器访问: http://localhost:3000
   - 默认会跳转到登录页面

## 后端配置

确保后端服务已启动，默认配置：
- 后端地址: `http://localhost:8080`
- API基础路径: `/api/admin`

如需修改，请编辑 `src/api/request.js` 中的 `baseURL`

## 功能说明

### 1. 管理员登录
- 路径: `/login`
- 输入用户名和密码登录

### 2. 首页
- 路径: `/dashboard`
- 显示系统统计信息

### 3. 会员管理
- 路径: `/members`
- 功能：
  - 新增会员（管理员代注册）
  - 查询会员列表（支持搜索、筛选）
  - 编辑会员信息
  - 冻结/解冻会员
  - 删除会员
  - 查看会员详情

### 4. 充值管理
- 路径: `/recharge`
- 功能：
  - 查询充值记录
  - 支持按会员ID、支付方式、时间范围筛选

### 5. 消费管理
- 路径: `/consumption`
- 功能：
  - 查询消费记录
  - 消费统计（总消费、上机费、点餐费等）
  - 支持多条件筛选

### 6. 座位管理
- 路径: `/seats`
- 功能：
  - 新增/编辑座位
  - 查询座位列表（支持状态筛选）
  - 座位状态管理（空闲、占用、故障、离线）
  - 远程开关机
  - 强制下机
  - 查看座位详情和上机记录

## 开发说明

### 项目结构
```
src/
├── api/              # API接口封装
│   ├── request.js    # axios配置
│   ├── auth.js       # 认证接口
│   ├── member.js     # 会员接口
│   ├── recharge.js   # 充值接口
│   ├── consumption.js # 消费接口
│   └── seat.js       # 座位接口
├── layouts/          # 布局组件
│   └── AdminLayout.vue
├── router/           # 路由配置
│   └── index.js
├── stores/           # Pinia状态管理
│   └── auth.js
├── styles/           # 全局样式
│   └── index.scss
├── utils/            # 工具函数
│   └── index.js
└── views/            # 页面组件
    ├── auth/         # 登录页
    ├── members/      # 会员管理
    ├── recharge/     # 充值管理
    ├── consumption/  # 消费管理
    └── seats/        # 座位管理
```

### 技术栈
- Vue 3 (Composition API)
- Vite
- Vue Router 4
- Pinia
- Axios
- Element Plus

### 注意事项
1. 所有接口请求会自动携带Token（从localStorage获取）
2. Token过期会自动跳转到登录页
3. 路由守卫会检查登录状态
4. 所有金额使用BigDecimal，前端显示保留2位小数

## 构建生产版本

```bash
npm run build
```

构建产物在 `dist` 目录

## 常见问题

### 1. 接口请求失败
- 检查后端服务是否启动
- 检查 `src/api/request.js` 中的 `baseURL` 配置
- 检查浏览器控制台的错误信息

### 2. 登录后无法访问页面
- 检查Token是否已保存到localStorage
- 检查路由守卫配置

### 3. 样式显示异常
- 确保已安装Element Plus
- 检查 `src/main.js` 中是否正确引入样式

