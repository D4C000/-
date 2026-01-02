import request from './request'

// 会员充值
export const rechargeMember = (data) => {
  return request({
    url: '/recharge',
    method: 'post',
    data
  })
}

// 查询充值记录
export const getRechargeRecords = (params) => {
  return request({
    url: '/recharge/records',
    method: 'get',
    params
  })
}

