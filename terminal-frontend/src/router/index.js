import { createRouter, createWebHistory } from 'vue-router'
import CheckInView from '../views/CheckInView.vue'

const routes = [
  { path: '/', redirect: '/checkin' },
  { path: '/checkin', name: 'checkin', component: CheckInView },
]

export default createRouter({
  history: createWebHistory(),
  routes,
})
