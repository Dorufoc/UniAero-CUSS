import { createRouter, createWebHistory } from 'vue-router'
import DashboardView from '../views/DashboardView.vue'
import TerminalsView from '../views/TerminalsView.vue'
import FlightsView from '../views/FlightsView.vue'

const routes = [
  { path: '/', redirect: '/dashboard' },
  { path: '/dashboard', name: 'dashboard', component: DashboardView },
  { path: '/terminals', name: 'terminals', component: TerminalsView },
  { path: '/flights', name: 'flights', component: FlightsView },
]

export default createRouter({
  history: createWebHistory(),
  routes,
})
