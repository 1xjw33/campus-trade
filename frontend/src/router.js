import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/', component: () => import('./views/Home.vue') },
  { path: '/login', component: () => import('./views/Login.vue') },
  { path: '/publish', component: () => import('./views/Publish.vue') }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router