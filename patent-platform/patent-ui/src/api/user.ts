import http from '@/utils/request'

/** 登录 */
export function login(data: { username: string; password: string }) {
  return http.post('/auth/login', data)
}

/** 获取用户信息 */
export function getUserInfo() {
  return http.get('/auth/userinfo')
}

/** 退出登录 */
export function logout() {
  return http.post('/auth/logout')
}

/** 用户列表 */
export function getUserList(params?: any) {
  return http.get('/system/user/list', { params })
}

/** 新增用户 */
export function addUser(data: any) {
  return http.post('/system/user', data)
}

/** 更新用户 */
export function updateUser(data: any) {
  return http.put('/system/user', data)
}

/** 删除用户 */
export function deleteUser(id: number) {
  return http.delete(`/system/user/${id}`)
}

/** 重置密码 */
export function resetPassword(id: number, password: string) {
  return http.put(`/system/user/${id}/password`, { password })
}
