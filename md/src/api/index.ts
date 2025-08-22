import type { LoginForm, RegisterForm } from '@/types/user'
import fetch from '@/utils/fetch'

const baseUrl = import.meta.env.VITE_APP_ENV === `production` ? import.meta.env.VITE_APP_BASE_API : ``
const token = useStorage(`token`, localStorage.getItem(`token`) || ``)
const headers = {
  Authorization: ``,
}
function getHeaders() {
  headers.Authorization = token.value
}
// 登录方法
export function login(data: LoginForm) {
  return fetch({
    url: `${baseUrl}/api/login`,
    headers: {
      isToken: false,
      repeatSubmit: false,
    },
    method: `post`,
    data,
  })
}

// 注册方法
export function register(data: RegisterForm) {
  return fetch({
    url: `${baseUrl}/api/register`,
    headers: {
      isToken: false,
    },
    method: `post`,
    data,
  })
}

// 退出方法
export function logout() {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/logout`,
    method: `post`,
    headers,
  })
}
export function getInfo() {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/getInfo`,
    method: `get`,
    headers,
  })
}
// 获取验证码
export function getCodeImg() {
  return fetch({
    url: `${baseUrl}/api/captchaImage`,
    headers: {
      isToken: false,
    },
    method: `get`,
    timeout: 20000,
  })
}
// 同步内容
export function syncDocuments(data: any) {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/articles/document/batch`,
    method: `post`,
    data,
    headers,
  })
}
export function getDocments(data: any) {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/articles/document/listAndHistory`,
    method: `get`,
    headers,
    params: data,
  })
}
export function getEditorConfig(id: number | string) {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/articles/editor-config/${id}`,
    method: `get`,
    headers,
  })
}

// 保存编辑器配置
export function saveEditorConfig(data: { id?: number | null, content: string }) {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/articles/editor-config`,
    method: `post`,
    data,
    headers,
  })
}

export function getSystemConfig(value: string) {
  getHeaders()
  return fetch({
    url: `${baseUrl}/api/system/config/configKey/keyword/${value}`,
    method: `get`,
    headers,
  })
}
