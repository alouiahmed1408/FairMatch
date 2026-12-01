import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// En dev, toutes les routes /api1 à /api5 passent par l'API Gateway (port 9990).
// Le navigateur appelle donc Vite (même origine) : pas de problème de CORS.
const gateway = process.env.VITE_GATEWAY || 'http://localhost:9990';
const proxy = Object.fromEntries(
  [1, 2, 3, 4, 5].map((n) => [`/api${n}`, { target: gateway, changeOrigin: true }])
);

export default defineConfig({ plugins: [react()], server: { port: 5173, proxy } });
