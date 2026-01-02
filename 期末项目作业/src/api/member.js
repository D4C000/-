import request from './request'

// 会员注册（管理员代注册）
export const registerMember = (data) => {
  return request({
    url: '/members/register',
    method: 'post',
    data
  })
}

// 查询会员列表
export const getMemberList = (params) => {
  return request({
    url: '/members',
    method: 'get',
    params
  })
}

// 查询会员详情
export const getMemberDetail = (memberId) => {
  return request({
    url: `/members/${memberId}`,
    method: 'get'
  })
}

// 更新会员信息
export const updateMember = (memberId, data) => {
  return request({
    url: `/members/${memberId}`,
    method: 'put',
    data
  })
}

// 删除/冻结会员
export const deleteMember = (memberId, action) => {
  return request({
    url: `/members/${memberId}`,
    method: 'delete',
    params: { action }
  })
}

