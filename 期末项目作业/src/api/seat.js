import request from './request'

// 查询座位列表
export const getSeatList = (params) => {
  return request({
    url: '/seats',
    method: 'get',
    params
  })
}

// 查询座位详情
export const getSeatDetail = (seatId) => {
  return request({
    url: `/seats/${seatId}`,
    method: 'get'
  })
}

// 创建座位
export const createSeat = (data) => {
  return request({
    url: '/seats',
    method: 'post',
    data
  })
}

// 更新座位信息
export const updateSeat = (seatId, data) => {
  return request({
    url: `/seats/${seatId}`,
    method: 'put',
    data
  })
}

// 更新座位状态
export const updateSeatStatus = (seatId, data) => {
  return request({
    url: `/seats/${seatId}/status`,
    method: 'put',
    data
  })
}

// 远程开机
export const powerOnSeat = (seatId) => {
  return request({
    url: `/seats/${seatId}/power-on`,
    method: 'post'
  })
}

// 远程关机
export const powerOffSeat = (seatId) => {
  return request({
    url: `/seats/${seatId}/power-off`,
    method: 'post'
  })
}

// 强制下机
export const forceStopSeat = (seatId, data) => {
  return request({
    url: `/seats/${seatId}/force-stop`,
    method: 'post',
    data
  })
}

// 查询上机记录
export const getSeatSessions = (params) => {
  return request({
    url: '/seats/sessions',
    method: 'get',
    params
  })
}

// 创建上机订单（让会员上机）
export const startSession = (data) => {
  return request({
    url: '/seats/start-session',
    method: 'post',
    data
  })
}

