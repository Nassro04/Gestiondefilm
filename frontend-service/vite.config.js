import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/movies': 'http://localhost:8888',
      '/users': 'http://localhost:8888',
      '/recommendations': 'http://localhost:8888'
    }
  }
})
