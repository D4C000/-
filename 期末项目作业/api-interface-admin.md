# 网吧会员管理系统 - 管理员端接口文档

## 1. 接口规范

### 1.1 基础信息
- **基础URL**: `http://localhost:8080/api/admin`
- **协议**: HTTP/HTTPS
- **数据格式**: JSON
- **字符编码**: UTF-8

### 1.2 认证方式
- 使用 JWT Token 认证
- 请求头格式: `Authorization: Bearer {token}`
- Token 有效期: 24小时

### 1.3 统一响应格式

**成功响应**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

**失败响应**:
```json
{
  "code": 400,
  "message": "错误信息",
  "data": null
}
```

### 1.4 状态码说明
| 状态码 | 说明 |
|--------|------|
| 200 | 成功 |
| 400 | 请求参数错误 |
| 401 | 未登录或Token过期 |
| 403 | 无权限访问 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

## 2. 管理员认证接口

### 2.1 管理员登录
**接口地址**: `POST /auth/login`

**请求参数**:
```json
{
  "username": "admin",
  "password": "123456"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "adminInfo": {
      "id": 1,
      "username": "admin",
      "role": "ADMIN",
      "loginTime": "2024-01-01 10:00:00"
    }
  }
}
```

---

## 3. 会员管理接口

### 3.1 会员注册（管理员代注册）
**接口地址**: `POST /members/register`

**请求参数**:
```json
{
  "username": "user001",
  "password": "123456",
  "phone": "13800138000",
  "realName": "张三",
  "idCard": "110101199001011234",
  "initialBalance": 100.00
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| username | String | 是 | 用户名，唯一 |
| password | String | 是 | 密码，6-20位 |
| phone | String | 是 | 手机号，11位 |
| realName | String | 否 | 真实姓名 |
| idCard | String | 否 | 身份证号 |
| initialBalance | BigDecimal | 否 | 初始余额，默认0 |

**响应示例**:
```json
{
  "code": 200,
  "message": "注册成功",
  "data": {
    "id": 1,
    "username": "user001",
    "phone": "13800138000",
    "balance": 100.00,
    "status": "ACTIVE",
    "registerTime": "2024-01-01 10:00:00"
  }
}
```

### 3.2 查询会员列表
**接口地址**: `GET /members`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| keyword | String | 否 | 搜索关键词（用户名/手机号） |
| status | String | 否 | 状态筛选：ACTIVE(正常), FROZEN(冻结), DELETED(删除) |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 100,
    "page": 1,
    "size": 10,
    "list": [
      {
        "id": 1,
        "username": "user001",
        "phone": "13800138000",
        "realName": "张三",
        "balance": 150.50,
        "status": "ACTIVE",
        "registerTime": "2024-01-01 10:00:00",
        "lastLoginTime": "2024-01-15 14:30:00"
      }
    ]
  }
}
```

### 3.3 查询会员详情
**接口地址**: `GET /members/{memberId}`

**路径参数**:
| 参数 | 类型 | 说明 |
|------|------|------|
| memberId | Long | 会员ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "id": 1,
    "username": "user001",
    "phone": "13800138000",
    "realName": "张三",
    "idCard": "110101199001011234",
    "balance": 150.50,
    "status": "ACTIVE",
    "registerTime": "2024-01-01 10:00:00",
    "lastLoginTime": "2024-01-15 14:30:00",
    "totalRecharge": 500.00,
    "totalConsume": 349.50
  }
}
```

### 3.4 更新会员信息
**接口地址**: `PUT /members/{memberId}`

**请求参数**:
```json
{
  "phone": "13900139000",
  "realName": "张三",
  "status": "ACTIVE"
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| phone | String | 否 | 手机号 |
| realName | String | 否 | 真实姓名 |
| status | String | 否 | 状态：ACTIVE, FROZEN |

**响应示例**:
```json
{
  "code": 200,
  "message": "更新成功",
  "data": null
}
```

### 3.5 删除/冻结会员
**接口地址**: `DELETE /members/{memberId}`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| action | String | 是 | FREEZE(冻结), DELETE(删除) |

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": null
}
```

---

## 4. 充值管理接口

### 4.1 会员充值
**接口地址**: `POST /recharge`

**请求参数**:
```json
{
  "memberId": 1,
  "amount": 100.00,
  "paymentMethod": "CASH",
  "remark": "现金充值"
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| memberId | Long | 是 | 会员ID |
| amount | BigDecimal | 是 | 充值金额，必须>0 |
| paymentMethod | String | 是 | 支付方式：CASH(现金), ALIPAY(支付宝), WECHAT(微信), BANK(银行卡) |
| remark | String | 否 | 备注 |

**响应示例**:
```json
{
  "code": 200,
  "message": "充值成功",
  "data": {
    "id": 1,
    "memberId": 1,
    "memberName": "user001",
    "amount": 100.00,
    "balanceBefore": 150.50,
    "balanceAfter": 250.50,
    "paymentMethod": "CASH",
    "operator": "admin",
    "createTime": "2024-01-15 15:00:00"
  }
}
```

### 4.2 查询充值记录
**接口地址**: `GET /recharge/records`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| memberId | Long | 否 | 会员ID筛选 |
| startTime | String | 否 | 开始时间，格式：yyyy-MM-dd HH:mm:ss |
| endTime | String | 否 | 结束时间，格式：yyyy-MM-dd HH:mm:ss |
| paymentMethod | String | 否 | 支付方式筛选 |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 50,
    "page": 1,
    "size": 10,
    "list": [
      {
        "id": 1,
        "memberId": 1,
        "memberName": "user001",
        "amount": 100.00,
        "balanceBefore": 150.50,
        "balanceAfter": 250.50,
        "paymentMethod": "CASH",
        "operator": "admin",
        "createTime": "2024-01-15 15:00:00"
      }
    ]
  }
}
```

---

## 5. 消费管理接口

### 5.1 查询消费记录
**接口地址**: `GET /consumption/records`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| memberId | Long | 否 | 会员ID筛选 |
| startTime | String | 否 | 开始时间 |
| endTime | String | 否 | 结束时间 |
| type | String | 否 | 消费类型：PC_FEE(上机费), ORDER(点餐), OTHER(其他) |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 200,
    "page": 1,
    "size": 10,
    "list": [
      {
        "id": 1,
        "memberId": 1,
        "memberName": "user001",
        "type": "PC_FEE",
        "amount": 15.50,
        "balanceBefore": 250.50,
        "balanceAfter": 235.00,
        "description": "PC-001上机费用，时长：62分钟",
        "createTime": "2024-01-15 16:00:00"
      },
      {
        "id": 2,
        "memberId": 1,
        "memberName": "user001",
        "type": "ORDER",
        "amount": 25.00,
        "balanceBefore": 235.00,
        "balanceAfter": 210.00,
        "description": "订单#1001，包含：可乐x2，薯片x1",
        "createTime": "2024-01-15 16:30:00"
      }
    ]
  }
}
```

### 5.2 查询消费统计
**接口地址**: `GET /consumption/statistics`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| startTime | String | 否 | 开始时间，默认当天 |
| endTime | String | 否 | 结束时间，默认当天 |
| memberId | Long | 否 | 会员ID筛选 |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "totalAmount": 1250.50,
    "pcFeeAmount": 800.00,
    "orderAmount": 400.50,
    "otherAmount": 50.00,
    "totalCount": 150,
    "memberCount": 30
  }
}
```

---

## 6. 座位管理接口

### 6.1 查询座位列表
**接口地址**: `GET /seats`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认20 |
| status | String | 否 | 状态筛选：IDLE(空闲), OCCUPIED(占用), FAULT(故障), OFFLINE(离线) |
| area | String | 否 | 区域筛选 |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 50,
    "page": 1,
    "size": 20,
    "list": [
      {
        "id": 1,
        "seatNumber": "A-001",
        "area": "A区",
        "status": "OCCUPIED",
        "pricePerHour": 5.00,
        "currentMemberId": 1,
        "currentMemberName": "user001",
        "startTime": "2024-01-15 14:00:00",
        "duration": 120,
        "isOnline": true,
        "lastUpdateTime": "2024-01-15 16:00:00"
      },
      {
        "id": 2,
        "seatNumber": "A-002",
        "area": "A区",
        "status": "IDLE",
        "pricePerHour": 5.00,
        "currentMemberId": null,
        "currentMemberName": null,
        "startTime": null,
        "duration": 0,
        "isOnline": true,
        "lastUpdateTime": "2024-01-15 15:30:00"
      },
      {
        "id": 3,
        "seatNumber": "A-003",
        "area": "A区",
        "status": "FAULT",
        "pricePerHour": 5.00,
        "currentMemberId": null,
        "currentMemberName": null,
        "startTime": null,
        "duration": 0,
        "isOnline": false,
        "faultReason": "硬件故障",
        "lastUpdateTime": "2024-01-15 10:00:00"
      }
    ]
  }
}
```

### 6.2 查询座位详情
**接口地址**: `GET /seats/{seatId}`

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "id": 1,
    "seatNumber": "A-001",
    "area": "A区",
    "status": "OCCUPIED",
    "pricePerHour": 5.00,
    "currentMemberId": 1,
    "currentMemberName": "user001",
    "startTime": "2024-01-15 14:00:00",
    "duration": 120,
    "estimatedCost": 10.00,
    "isOnline": true,
    "faultReason": null,
    "createTime": "2024-01-01 00:00:00",
    "lastUpdateTime": "2024-01-15 16:00:00"
  }
}
```

### 6.3 创建座位
**接口地址**: `POST /seats`

**请求参数**:
```json
{
  "seatNumber": "A-051",
  "area": "A区",
  "pricePerHour": 5.00,
  "description": "新座位"
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| seatNumber | String | 是 | 座位编号，唯一 |
| area | String | 是 | 区域 |
| pricePerHour | BigDecimal | 是 | 每小时价格 |
| description | String | 否 | 描述 |

**响应示例**:
```json
{
  "code": 200,
  "message": "创建成功",
  "data": {
    "id": 51,
    "seatNumber": "A-051",
    "area": "A区",
    "status": "IDLE",
    "pricePerHour": 5.00
  }
}
```

### 6.4 更新座位信息
**接口地址**: `PUT /seats/{seatId}`

**请求参数**:
```json
{
  "seatNumber": "A-001",
  "area": "A区",
  "pricePerHour": 6.00,
  "status": "IDLE",
  "description": "更新描述"
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| seatNumber | String | 否 | 座位编号 |
| area | String | 否 | 区域 |
| pricePerHour | BigDecimal | 否 | 每小时价格 |
| status | String | 否 | 状态：IDLE, FAULT, OFFLINE |
| description | String | 否 | 描述 |

**响应示例**:
```json
{
  "code": 200,
  "message": "更新成功",
  "data": null
}
```

### 6.5 更新座位状态
**接口地址**: `PUT /seats/{seatId}/status`

**请求参数**:
```json
{
  "status": "FAULT",
  "faultReason": "硬件故障，需要维修"
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| status | String | 是 | 状态：IDLE, OCCUPIED, FAULT, OFFLINE |
| faultReason | String | 否 | 故障原因（状态为FAULT时必填） |

**响应示例**:
```json
{
  "code": 200,
  "message": "状态更新成功",
  "data": null
}
```

### 6.6 远程开机
**接口地址**: `POST /seats/{seatId}/power-on`

**请求参数**: 无

**响应示例**:
```json
{
  "code": 200,
  "message": "开机指令已发送",
  "data": {
    "seatId": 1,
    "seatNumber": "A-001",
    "action": "POWER_ON",
    "status": "SUCCESS",
    "executeTime": "2024-01-15 16:00:00"
  }
}
```

**业务说明**:
- 只有状态为 IDLE 或 OFFLINE 的座位可以开机
- 开机后状态变为 IDLE
- 需要与客户端/硬件系统集成实现实际开机

### 6.7 远程关机
**接口地址**: `POST /seats/{seatId}/power-off`

**请求参数**: 无

**响应示例**:
```json
{
  "code": 200,
  "message": "关机指令已发送",
  "data": {
    "seatId": 1,
    "seatNumber": "A-001",
    "action": "POWER_OFF",
    "status": "SUCCESS",
    "executeTime": "2024-01-15 16:00:00"
  }
}
```

**业务说明**:
- 如果座位正在被占用，会先结算费用再关机
- 关机后状态变为 OFFLINE
- 需要与客户端/硬件系统集成实现实际关机

### 6.8 强制下机
**接口地址**: `POST /seats/{seatId}/force-stop`

**请求参数**:
```json
{
  "reason": "管理员强制下机"
}
```

**参数说明**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| reason | String | 否 | 强制下机原因 |

**响应示例**:
```json
{
  "code": 200,
  "message": "强制下机成功",
  "data": {
    "seatId": 1,
    "seatNumber": "A-001",
    "memberId": 1,
    "memberName": "user001",
    "duration": 120,
    "cost": 10.00,
    "balanceBefore": 250.50,
    "balanceAfter": 240.50,
    "stopTime": "2024-01-15 16:00:00"
  }
}
```

### 6.9 查询上机记录
**接口地址**: `GET /seats/sessions`

**请求参数** (Query参数):
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| page | Integer | 否 | 页码，默认1 |
| size | Integer | 否 | 每页数量，默认10 |
| seatId | Long | 否 | 座位ID筛选 |
| memberId | Long | 否 | 会员ID筛选 |
| startTime | String | 否 | 开始时间 |
| endTime | String | 否 | 结束时间 |
| status | String | 否 | 状态：ONGOING(进行中), COMPLETED(已完成) |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 100,
    "page": 1,
    "size": 10,
    "list": [
      {
        "id": 1,
        "seatId": 1,
        "seatNumber": "A-001",
        "memberId": 1,
        "memberName": "user001",
        "startTime": "2024-01-15 14:00:00",
        "endTime": "2024-01-15 16:00:00",
        "duration": 120,
        "cost": 10.00,
        "status": "COMPLETED",
        "stopType": "NORMAL"
      }
    ]
  }
}
```

---

## 7. 数据模型

### 7.1 会员表 (Member)
```sql
CREATE TABLE member (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(11) UNIQUE NOT NULL,
    real_name VARCHAR(50),
    id_card VARCHAR(18),
    balance DECIMAL(10,2) DEFAULT 0.00,
    status VARCHAR(20) DEFAULT 'ACTIVE', -- ACTIVE, FROZEN, DELETED
    register_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    last_login_time DATETIME,
    total_recharge DECIMAL(10,2) DEFAULT 0.00,
    total_consume DECIMAL(10,2) DEFAULT 0.00,
    INDEX idx_username (username),
    INDEX idx_phone (phone),
    INDEX idx_status (status)
);
```

### 7.2 管理员表 (Admin)
```sql
CREATE TABLE admin (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,CREATE TABLE admin (
      id BIGINT PRIMARY KEY AUTO_INCREMENT,
      username VARCHAR(50) UNIQUE NOT NULL,
      password VARCHAR(255) NOT NULL,
      role VARCHAR(20) DEFAULT 'ADMIN',
      create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
      last_login_time DATETIME
      );
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'ADMIN',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    last_login_time DATETIME
);
```

### 7.3 座位表 (Seat)
```sql
CREATE TABLE seat (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    seat_number VARCHAR(50) UNIQUE NOT NULL,
    area VARCHAR(50) NOT NULL,
    status VARCHAR(20) DEFAULT 'IDLE', -- IDLE, OCCUPIED, FAULT, OFFLINE
    price_per_hour DECIMAL(10,2) NOT NULL,
    current_member_id BIGINT,
    start_time DATETIME,
    is_online BOOLEAN DEFAULT TRUE,
    fault_reason VARCHAR(255),
    description VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    last_update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_area (area),
    FOREIGN KEY (current_member_id) REFERENCES member(id)
);
```

### 7.4 上机会话表 (Session)
```sql
CREATE TABLE session (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    seat_id BIGINT NOT NULL,
    member_id BIGINT NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME,
    duration INT, -- 分钟
    cost DECIMAL(10,2),
    status VARCHAR(20) DEFAULT 'ONGOING', -- ONGOING, COMPLETED
    stop_type VARCHAR(20), -- NORMAL, FORCE, AUTO
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (seat_id) REFERENCES seat(id),
    FOREIGN KEY (member_id) REFERENCES member(id),
    INDEX idx_member_id (member_id),
    INDEX idx_seat_id (seat_id),
    INDEX idx_start_time (start_time)
);
```

### 7.5 充值记录表 (Recharge)
```sql
CREATE TABLE recharge (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    member_id BIGINT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    balance_before DECIMAL(10,2) NOT NULL,
    balance_after DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(20) NOT NULL, -- CASH, ALIPAY, WECHAT, BANK
    operator VARCHAR(50) NOT NULL,
    remark VARCHAR(255),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (member_id) REFERENCES member(id),
    INDEX idx_member_id (member_id),
    INDEX idx_create_time (create_time)
);
```

### 7.6 消费记录表 (Consumption)
```sql
CREATE TABLE consumption (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    member_id BIGINT NOT NULL,
    type VARCHAR(20) NOT NULL, -- PC_FEE, ORDER, OTHER
    amount DECIMAL(10,2) NOT NULL,
    balance_before DECIMAL(10,2) NOT NULL,
    balance_after DECIMAL(10,2) NOT NULL,
    description VARCHAR(255),
    related_id BIGINT, -- 关联的session_id或order_id
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (member_id) REFERENCES member(id),
    INDEX idx_member_id (member_id),
    INDEX idx_type (type),
    INDEX idx_create_time (create_time)
);
```

---

## 8. 业务规则说明

### 8.1 会员管理
- 用户名和手机号必须唯一
- 会员状态：ACTIVE(正常), FROZEN(冻结), DELETED(删除)
- 冻结的会员不能登录和消费
- 删除的会员数据保留但标记为已删除

### 8.2 充值管理
- 充值金额必须大于0
- 充值后立即更新会员余额
- 记录充值前后余额变化
- 支持多种支付方式

### 8.3 座位管理
- **座位状态**：
  - IDLE(空闲)：可以上机
  - OCCUPIED(占用)：正在使用中
  - FAULT(故障)：需要维修，不能使用
  - OFFLINE(离线)：设备离线，不能使用
- **上机流程**：
  1. 检查座位状态是否为IDLE
  2. 检查会员余额是否足够（至少1小时费用）
  3. 更新座位状态为OCCUPIED，记录开始时间
  4. 创建上机会话记录
- **下机流程**：
  1. 计算使用时长（分钟）
  2. 计算费用（按分钟计费，向上取整）
  3. 扣除会员余额（余额不足时提示）
  4. 更新座位状态为IDLE
  5. 更新会话记录为COMPLETED
- **远程开关机**：
  - 需要与硬件系统集成（可通过MQTT、WebSocket等方式）
  - 开机：发送开机指令，更新座位状态
  - 关机：如果正在使用，先结算费用再关机

### 8.4 计费规则
- 按分钟计费，不足1分钟按1分钟计算
- 计算公式：`费用 = ceil(使用分钟数) * (每小时价格 / 60)`
- 下机时实时扣费
- 余额不足时不能上机或强制下机

### 8.5 权限控制
- 所有管理员接口需要JWT Token认证
- 验证Token有效性和过期时间
- 记录操作日志（可选）

---

## 9. 错误码详细说明

| 错误码 | 说明 | 示例 |
|--------|------|------|
| 200 | 成功 | - |
| 400 | 请求参数错误 | 参数格式不正确 |
| 401 | 未登录 | Token无效或过期 |
| 403 | 无权限 | 非管理员访问 |
| 404 | 资源不存在 | 会员ID不存在 |
| 1001 | 用户名已存在 | 注册时用户名重复 |
| 1002 | 手机号已存在 | 注册时手机号重复 |
| 1003 | 会员已被冻结 | 操作冻结会员 |
| 1004 | 余额不足 | 上机或消费时余额不足 |
| 1005 | 座位不可用 | 座位状态为FAULT或OFFLINE |
| 1006 | 座位已被占用 | 上机时座位已被占用 |
| 1007 | 座位未被占用 | 下机时座位未被占用 |
| 1008 | 充值金额无效 | 充值金额<=0 |
| 500 | 服务器内部错误 | 数据库异常等 |

---

## 10. 接口测试建议

### 10.1 测试工具
- Postman
- Apifox
- Swagger UI（建议集成到Spring Boot项目）

### 10.2 测试流程
1. 管理员登录获取Token
2. 创建测试会员
3. 为会员充值
4. 创建座位
5. 会员上机（模拟）
6. 查询上机记录
7. 强制下机
8. 查询消费记录

---

## 11. 开发建议

### 11.1 技术栈
- **后端框架**: Spring Boot 2.7+ / 3.x
- **数据库**: MySQL 8.0+
- **ORM**: MyBatis Plus / JPA
- **认证**: Spring Security + JWT
- **参数校验**: Hibernate Validator
- **API文档**: Swagger / Knife4j

### 11.2 项目结构建议
```
src/main/java/com/netbar/admin/
├── controller/     # 控制器
├── service/        # 业务逻辑
├── mapper/         # 数据访问
├── entity/         # 实体类
├── dto/            # 数据传输对象
├── vo/             # 视图对象
├── config/         # 配置类
├── util/           # 工具类
└── exception/      # 异常处理
```

### 11.3 注意事项
- 所有金额使用BigDecimal，避免精度问题
- 时间统一使用LocalDateTime
- 密码需要加密存储（BCrypt）
- 接口需要参数校验
- 异常统一处理
- 操作日志记录（可选）
- 事务管理确保数据一致性

---

**文档版本**: v1.0  
**最后更新**: 2024-01-15  
**维护者**: 开发团队

