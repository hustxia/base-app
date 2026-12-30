import { defineConfig, loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd(), '')
  // 默认指向微服务网关 8080；若要连单体版（8140），在 .env.development 覆盖 VITE_APP_PROXY_TARGET
  const target = env.VITE_APP_PROXY_TARGET || 'http://127.0.0.1:8080'

  return {
    plugins: [vue()],
    resolve: {
      alias: {
        '@': fileURLToPath(new URL('./src', import.meta.url))
      }
    },
    server: {
      port: 9040,
      proxy: {
        '/dev-api': {
          target,
          changeOrigin: true,
          rewrite: (p) => p.replace(/^\/dev-api(\/api\/demo)?/, '')
        },
        // 静态素材与上传文件走网关（微服务形态下必须显式代理，漏配会整页显示占位图）
        '/img': { target, changeOrigin: true },
        '/uploads': { target, changeOrigin: true }
      }
    }
  }
})
