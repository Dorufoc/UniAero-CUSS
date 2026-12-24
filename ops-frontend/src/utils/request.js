import axios from 'axios'

// 运维前端统一 axios 实例。
// 默认走 /api（→ central-server :8080）；查终端状态时用 /terminal-api（→ terminal-backend :8081）。
const request = axios.create({ baseURL: '/api', timeout: 10000 })

export const terminalRequest = axios.create({
  baseURL: '/terminal-api',
  timeout: 10000,
})

export default request
