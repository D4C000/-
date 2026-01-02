import request from './request'

// 查询消费记录
export const getConsumptionRecords = (params) => {
  return request({
    url: '/consumption/records',
    method: 'get',
    params
  })
}

// 查询消费统计
export const getConsumptionStatistics = (params) => {
  return request({
    url: '/consumption/statistics',
    method: 'get',
    params
  })
}

