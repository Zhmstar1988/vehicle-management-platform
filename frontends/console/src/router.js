import { createRouter, createWebHistory } from 'vue-router'
const routes = [
  { path: '/login', component: () => import('./views/Login.vue') },
  { path: '/', component: () => import('./layout/MainLayout.vue'), children: [
    { path: '', component: () => import('./views/Dashboard.vue') },
    { path: 'vehicle', component: () => import('./views/Vehicle.vue') },
    { path: 'maintenance', component: () => import('./views/Maintenance.vue') }
  ]}
]
export default createRouter({ history: createWebHistory(), routes })
