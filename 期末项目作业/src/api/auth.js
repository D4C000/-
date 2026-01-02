import request from './request'

// 管理员登录
export const adminLogin = (data) => {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

