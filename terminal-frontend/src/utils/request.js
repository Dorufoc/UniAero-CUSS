import axios from 'axios'

// 统一 axios 实例，后续所有终端前端请求都走这个
const request = axios.create({
  baseURL: '/api',
  timeout: 10000,
})

request.interceptors.response.use(
  (r) => r.data,
  (e) => Promise.reject(e),
)

export default request
