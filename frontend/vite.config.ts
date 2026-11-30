import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    // During development, forward /api/* to Spring Boot. The browser only ever talks to the Vite
    // server (same origin), so no CORS configuration is needed on the backend yet.
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
