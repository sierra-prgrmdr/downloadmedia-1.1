<template>
  <div class="admin-layout">

    <aside class="sidebar">
      <div class="sidebar-logo">
        <span class="logo-icon">📷</span> Download Media UHD
      </div>
      <nav class="sidebar-nav">
        <router-link to="/admin">📊 Estadísticas</router-link>
        <router-link to="/admin/clientes-directos">👤 Administrador</router-link>
        <router-link to="/admin/clientes-finales">👥 Cliente</router-link>
        <router-link to="/admin/archivos">🗂️ Archivos</router-link>
      </nav>
      <div class="sidebar-footer">
        <router-link to="/login">↩ Cerrar Sesión</router-link>
      </div>
    </aside>

    <main class="main-panel">

      <div class="dash-header">
        <div>
          <h1 class="page-title">Estadísticas</h1>
          <p class="sub">Bienvenido de nuevo, aquí tienes un resumen de la actividad reciente.</p>
        </div>
      </div>

      <!-- Stats -->
      <div class="stats-grid">
        <div class="stat-card">
          <p class="stat-label">Total Archivos</p>
          <h2 class="stat-num">{{ totalArch }}</h2>
          <p class="stat-change green">Archivos en plataforma</p>
        </div>
        <div class="stat-card">
          <p class="stat-label">Clientes Directos</p>
          <h2 class="stat-num">{{ totalCD }}</h2>
          <p class="stat-change green">Fotógrafos registrados</p>
        </div>
        <div class="stat-card">
          <p class="stat-label">Clientes Finales</p>
          <h2 class="stat-num">{{ totalCF }}</h2>
          <p class="stat-change green">Clientes activos</p>
        </div>
        <div class="stat-card">
          <p class="stat-label">Fotos</p>
          <h2 class="stat-num">{{ totalFotos }}</h2>
          <p class="stat-change">de {{ totalArch }} archivos</p>
        </div>
      </div>

      <!-- Tabla últimos archivos -->
      <div class="card">
        <p class="card-title">Archivos Recientes</p>
        <table>
          <thead>
            <tr>
              <th>Nombre</th><th>Tipo</th><th>Calidad</th><th>Fecha</th><th>Cliente Directo</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="archivos.length === 0">
              <td colspan="5" class="empty-row">No hay archivos registrados</td>
            </tr>
            <tr v-for="a in archivos.slice(0,5)" :key="a.id">
              <td>{{ a.nombre }}</td>
              <td><span :class="a.tipo === 'foto' ? 'badge-foto' : 'badge-video'">{{ a.tipo }}</span></td>
              <td><span class="badge-cal">{{ a.calidad }}</span></td>
              <td>{{ a.fecha }}</td>
              <td>{{ a.clienteDirecto?.nombre }}</td>
            </tr>
          </tbody>
        </table>
      </div>

    </main>
  </div>
</template>

<script>
import axios from 'axios'
export default {
  name: 'AdminDashboardView',
  data() { return { totalCD: 0, totalCF: 0, totalArch: 0, totalFotos: 0, archivos: [] } },
  async mounted() {
    try {
      const [cd, cf, arch] = await Promise.all([
        axios.get('/api/clientes-directos'),
        axios.get('/api/clientes-finales'),
        axios.get('/api/archivos')
      ])
      this.totalCD    = cd.data.length
      this.totalCF    = cf.data.length
      this.totalArch  = arch.data.length
      this.totalFotos = arch.data.filter(a => a.tipo === 'foto').length
      this.archivos   = arch.data
    } catch (e) { console.error(e) }
  }
}
</script>

<style scoped>
.dash-header { display:flex; justify-content:space-between; align-items:center; margin-bottom:24px; }
.sub { color:#8b949e; font-size:0.875rem; margin-top:4px; }

.stats-grid { display:grid; grid-template-columns:repeat(4,1fr); gap:16px; margin-bottom:24px; }

.stat-card {
  background:#161b22;
  border:1px solid #30363d;
  border-radius:10px;
  padding:20px;
}
.stat-label { font-size:0.78rem; color:#8b949e; margin-bottom:8px; text-transform:uppercase; letter-spacing:.05em; }
.stat-num   { font-size:2rem; font-weight:700; color:#e6edf3; margin-bottom:6px; }
.stat-change { font-size:0.78rem; color:#8b949e; }
.green { color:#3fb950 !important; }

.empty-row { text-align:center; color:#8b949e; padding:24px !important; }

.badge-foto  { background:rgba(37,99,235,.2);  color:#60a5fa; padding:3px 8px; border-radius:4px; font-size:0.78rem; font-weight:600; }
.badge-video { background:rgba(220,38,38,.2);  color:#f87171; padding:3px 8px; border-radius:4px; font-size:0.78rem; font-weight:600; }
.badge-cal   { background:rgba(126,34,206,.2); color:#c084fc; padding:3px 8px; border-radius:4px; font-size:0.78rem; font-weight:600; }
</style>
