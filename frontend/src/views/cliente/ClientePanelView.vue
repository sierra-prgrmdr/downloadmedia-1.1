<template>
  <div class="cliente-layout">

    <header class="cliente-header">
      <div class="header-logo">📷 Download Media UHD</div>
      <div class="header-actions">
        <span class="welcome">Bienvenido, {{ nombre }}</span>
        <router-link to="/login" class="btn-logout">🚪 Salir</router-link>
      </div>
    </header>

    <main class="cliente-main">
      <h1 class="page-title">🗂️ Mis Archivos</h1>

      <!-- Sin archivos -->
      <div v-if="lista.length === 0" class="card empty-state">
        <span class="empty-icon">📭</span>
        <p>No tienes archivos disponibles por el momento.</p>
      </div>

      <!-- Grid de archivos -->
      <div class="archivos-grid">
        <div v-for="a in lista" :key="a.id" class="archivo-card">
          <div class="archivo-preview">
            <span v-if="a.tipo === 'foto'" class="tipo-icon">📷</span>
            <span v-else class="tipo-icon">🎬</span>
          </div>
          <div class="archivo-info">
            <h4>{{ a.nombre }}</h4>
            <p>{{ a.tipo === 'foto' ? 'Fotografía' : 'Video' }} · {{ a.calidad }}</p>
            <p class="fecha">📅 {{ a.fecha }}</p>
          </div>
          <a :href="a.url" target="_blank" class="btn btn-primary btn-sm btn-descargar">
            ⬇ Descargar
          </a>
        </div>
      </div>
    </main>

  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'ClientePanelView',
  data() {
    return {
      lista: [],
      nombre: 'Cliente'
    }
  },
  async mounted() {
    try {
      const res = await axios.get('/api/archivos')
      this.lista = res.data
    } catch (e) { console.error(e) }
  }
}
</script>

<style scoped>
.cliente-layout { min-height: 100vh; background: #f0f2f5; }

.cliente-header {
  background: #1a1a2e;
  color: white;
  padding: 16px 32px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-logo { font-size: 1.2rem; font-weight: 700; }

.header-actions { display: flex; align-items: center; gap: 20px; }

.welcome { font-size: 0.9rem; color: rgba(255,255,255,0.8); }

.btn-logout {
  color: rgba(255,255,255,0.8);
  text-decoration: none;
  font-size: 0.88rem;
  padding: 6px 14px;
  border: 1px solid rgba(255,255,255,0.3);
  border-radius: 6px;
  transition: all 0.2s;
}

.btn-logout:hover { background: rgba(255,255,255,0.1); color: white; }

.cliente-main { padding: 30px 32px; max-width: 1200px; margin: 0 auto; }

.page-title { font-size: 1.5rem; font-weight: 700; color: #1a1a2e; margin-bottom: 24px; }

.empty-state {
  text-align: center;
  padding: 60px;
  color: #999;
}

.empty-icon { font-size: 3rem; display: block; margin-bottom: 12px; }

.archivos-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
}

.archivo-card {
  background: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.09);
  display: flex;
  flex-direction: column;
}

.archivo-preview {
  background: #1a1a2e;
  height: 140px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.tipo-icon { font-size: 3.5rem; }

.archivo-info { padding: 16px; flex: 1; }

.archivo-info h4 {
  font-size: 0.95rem;
  font-weight: 700;
  color: #1a1a2e;
  margin-bottom: 6px;
  word-break: break-all;
}

.archivo-info p { font-size: 0.82rem; color: #777; margin-bottom: 4px; }

.fecha { color: #aaa !important; font-size: 0.78rem !important; }

.btn-descargar {
  margin: 0 16px 16px;
  text-align: center;
  text-decoration: none;
  display: block;
}
</style>
