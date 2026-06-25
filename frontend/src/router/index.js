import { createRouter, createWebHistory } from 'vue-router'

import LoginView              from '../views/LoginView.vue'
import AdminDashboardView     from '../views/admin/AdminDashboardView.vue'
import ClienteDirectoView     from '../views/admin/ClienteDirectoView.vue'
import ClienteFinalView       from '../views/admin/ClienteFinalView.vue'
import ArchivoView            from '../views/admin/ArchivoView.vue'
import ClientePanelView       from '../views/cliente/ClientePanelView.vue'

const routes = [
  { path: '/',                redirect: '/login' },
  { path: '/login',           component: LoginView },

  // Rutas del administrador (cliente directo)
  { path: '/admin',           component: AdminDashboardView },
  { path: '/admin/clientes-directos', component: ClienteDirectoView },
  { path: '/admin/clientes-finales',  component: ClienteFinalView },
  { path: '/admin/archivos',          component: ArchivoView },

  // Rutas del cliente final
  { path: '/cliente',         component: ClientePanelView }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
