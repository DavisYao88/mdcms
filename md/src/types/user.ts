// 登录表单
export interface LoginForm {
  username: string
  password: string
  rememberMe: boolean
  code: string
  uuid: string
}
// 注册表单
export interface RegisterForm {
  username: string
  password: string
  confirmPassword: string
  code: string
  uuid: string
}
