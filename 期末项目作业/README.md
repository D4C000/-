# 网吧会员管理系统 - 管理员端前端

## 项目简介

这是网吧会员管理系统的管理员端前端项目，基于 Vue 3 + Vite + Element Plus 开发。

## 技术栈

- Vue 3 (Composition API)
- Vite
- Vue Router 4
- Pinia (状态管理)
- Axios (HTTP请求)
- Element Plus (UI组件库)
- Sass (样式预处理器)

## 项目结构

```
src/
├── api/              # API接口封装
├── assets/           # 静态资源
├── components/       # 公共组件
├── router/           # 路由配置
├── stores/           # Pinia状态管理
├── styles/           # 全局样式
├── utils/            # 工具函数
├── views/            # 页面组件
│   ├── auth/         # 认证相关
│   ├── members/      # 会员管理
│   ├── recharge/     # 充值管理
│   ├── consumption/  # 消费管理
│   └── seats/        # 座位管理
├── App.vue           # 根组件
└── main.js           # 入口文件
```

## 安装依赖

```bash
npm install
```

## 开发运行

```bash
npm run dev
```

访问 http://localhost:3000

## 构建生产版本

```bash
npm run build
```

## 功能模块

1. **管理员登录** - 管理员身份认证
2. **会员管理** - 会员注册、查询、更新、删除/冻结
3. **充值管理** - 会员充值、充值记录查询
4. **消费管理** - 消费记录查询、消费统计
5. **座位管理** - 座位列表、状态管理、远程开关机、上机记录

## 接口配置

默认后端接口地址：`http://localhost:8080/api/admin`

可在 `src/api/request.js` 中修改 `baseURL`

## 注意事项

- 需要先启动后端服务
- Token存储在localStorage中
- 所有接口请求会自动携带Token
- Token过期会自动跳转到登录页

