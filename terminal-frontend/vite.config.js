import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'

// 终端前端开发服务器：5173
// 通过 /api 代理到终端本地后端 (terminal-backend)，默认 8081
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8081',
        changeOrigin: true,
      },
    },
  },
})
