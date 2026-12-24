import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'

// 运维前端开发服务器：5174
// /api 代理到总服务器 central-server (8080)
// /terminal-api 代理到终端本地后端 terminal-backend (8081)，便于远程查看终端状态
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5174,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/terminal-api': {
        target: 'http://localhost:8081',
        changeOrigin: true,
        rewrite: (p) => p.replace(/^\/terminal-api/, '/api'),
      },
    },
  },
})
