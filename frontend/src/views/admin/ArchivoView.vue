<template>
  <div class="admin-layout">
    <aside class="sidebar">
      <div class="sidebar-logo"><span class="logo-icon">📷</span> Download Media UHD</div>
      <nav class="sidebar-nav">
        <router-link to="/admin">📊 Estadísticas</router-link>
        <router-link to="/admin/clientes-directos">👤 Administrador</router-link>
        <router-link to="/admin/clientes-finales">👥 Cliente</router-link>
        <router-link to="/admin/archivos">🗂️ Archivos</router-link>
      </nav>
      <div class="sidebar-footer"><router-link to="/login">↩ Cerrar Sesión</router-link></div>
    </aside>

    <main class="main-panel">
      <h1 class="page-title">🗂️ Gestión de Archivos Multimedia</h1>

      <div class="card">
        <p class="card-title">{{ modoEdicion ? '✏️ Actualizar Archivo' : '➕ Registrar Archivo' }}</p>
        <div class="form-grid">
          <div class="field"><label>Nombre del archivo</label>
            <input v-model="form.nombre" placeholder="Ej: BODA_ANA_001.jpg" /></div>
          <div class="field"><label>Tipo</label>
            <select v-model="form.tipo">
              <option value="" disabled>-- Seleccionar tipo --</option>
              <option value="foto">📷 Foto</option>
              <option value="video">🎬 Video</option>
            </select>
          </div>
          <div class="field"><label>Calidad</label>
            <select v-model="form.calidad">
              <option value="" disabled>-- Seleccionar calidad --</option>
              <option value="HD">HD</option>
              <option value="4K">4K</option>
              <option value="UHD">UHD</option>
            </select>
          </div>
          <div class="field"><label>Fecha</label>
            <input v-model="form.fecha" type="date" /></div>
          <div class="field field-full"><label>URL del archivo</label>
            <input v-model="form.url" placeholder="https://storage.dmuhd.com/archivo.jpg" /></div>
          <div class="field field-full"><label>Cliente Directo (fotógrafo)</label>
            <select v-model="form.clienteDirectoId">
              <option value="" disabled>-- Seleccionar Cliente Directo --</option>
              <option v-for="cd in clientesDirectos" :key="cd.id" :value="cd.id">{{ cd.nombre }}</option>
            </select>
          </div>
        </div>
        <div class="form-botones">
          <button v-if="!modoEdicion" class="btn btn-success" @click="guardar">Guardar</button>
          <button v-if="modoEdicion"  class="btn btn-warning" @click="actualizar">Actualizar</button>
          <button class="btn btn-secondary" @click="limpiar">Limpiar</button>
        </div>
        <div v-if="msg" :class="msg.tipo">{{ msg.texto }}</div>
      </div>

      <div class="card">
        <div class="tabla-header">
          <h2>Lista de Archivos <span class="badge-count">{{ lista.length }}</span></h2>
          <button class="btn btn-secondary btn-sm" @click="cargar">↻ Refrescar</button>
        </div>
        <table>
          <thead>
            <tr><th>ID</th><th>Nombre</th><th>Tipo</th><th>Calidad</th><th>Fecha</th><th>URL</th><th>Fotógrafo</th><th>Acciones</th></tr>
          </thead>
          <tbody>
            <tr v-if="lista.length === 0"><td colspan="8" class="empty-row">No hay archivos registrados</td></tr>
            <tr v-for="a in lista" :key="a.id">
              <td><span class="id-badge">{{ a.id }}</span></td>
              <td><strong>{{ a.nombre }}</strong></td>
              <td>
                <span v-if="a.tipo === 'foto'"  class="badge-foto">📷 Foto</span>
                <span v-else                     class="badge-video">🎬 Video</span>
              </td>
              <td><span class="badge-cal">{{ a.calidad }}</span></td>
              <td>{{ a.fecha }}</td>
              <td><a :href="a.url" target="_blank" class="url-link">Ver →</a></td>
              <td>{{ a.clienteDirecto?.nombre }}</td>
              <td class="acciones">
                <button class="btn btn-warning btn-sm" @click="editar(a)">Editar</button>
                <button class="btn btn-danger  btn-sm" @click="eliminar(a.id)">Eliminar</button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </main>
  </div>
</template>

<script>
import axios from 'axios'
import archivoService        from '../../services/archivoService'
import clienteDirectoService from '../../services/clienteDirectoService'
export default {
  name: 'ArchivoView',
  data() {
    return {
      lista: [], clientesDirectos: [],
      form: { id:null, nombre:'', tipo:'', calidad:'', fecha:'', url:'', clienteDirectoId:'' },
      msg: null
    }
  },
  computed: { modoEdicion() { return this.form.id !== null } },
  mounted() { this.cargar(); this.cargarCD() },
  methods: {
    async cargar() {
      try { this.lista = (await archivoService.listar()).data }
      catch { this.mostrar('Error al cargar', 'msg-error') }
    },
    async cargarCD() {
      try { this.clientesDirectos = (await clienteDirectoService.listar()).data }
      catch { console.error('Error cargando CDs') }
    },
    payload() {
      const { id, clienteDirectoId, ...rest } = this.form
      return { ...rest, clienteDirecto: { id: clienteDirectoId } }
    },
    async guardar() {
      try {
        await axios.post('/api/archivos', this.payload())
        this.mostrar('Archivo registrado ✔', 'msg-exito')
        this.limpiar(); this.cargar()
      } catch (e) { this.mostrar(e.response?.data || 'Error al guardar', 'msg-error') }
    },
    async actualizar() {
      try {
        await axios.put(`/api/archivos/${this.form.id}`, this.payload())
        this.mostrar('Actualizado ✔', 'msg-exito')
        this.limpiar(); this.cargar()
      } catch (e) { this.mostrar(e.response?.data || 'Error', 'msg-error') }
    },
    async eliminar(id) {
      if (!confirm('¿Eliminar este archivo?')) return
      try { await archivoService.eliminar(id); this.mostrar('Eliminado ✔', 'msg-exito'); this.cargar() }
      catch (e) { this.mostrar(e.response?.data || 'Error', 'msg-error') }
    },
    editar(a) { this.form = { ...a, clienteDirectoId: a.clienteDirecto?.id } },
    limpiar()  { this.form = { id:null, nombre:'', tipo:'', calidad:'', fecha:'', url:'', clienteDirectoId:'' } },
    mostrar(texto, tipo) { this.msg = { texto, tipo }; setTimeout(() => { this.msg = null }, 4000) }
  }
}
</script>

<style scoped>
.field       { display:flex; flex-direction:column; gap:6px; }
.field-full  { grid-column: 1 / -1; }
label        { font-size:0.78rem; font-weight:600; color:#8b949e; }
.acciones    { display:flex; gap:8px; }
.empty-row   { text-align:center; color:#8b949e; padding:28px !important; }
.id-badge    { background:#21262d; color:#8b949e; padding:2px 8px; border-radius:4px; font-size:0.8rem; }
.badge-foto  { background:rgba(37,99,235,.2);  color:#60a5fa; padding:3px 8px; border-radius:4px; font-size:0.78rem; font-weight:600; }
.badge-video { background:rgba(220,38,38,.2);  color:#f87171; padding:3px 8px; border-radius:4px; font-size:0.78rem; font-weight:600; }
.badge-cal   { background:rgba(126,34,206,.2); color:#c084fc; padding:3px 8px; border-radius:4px; font-size:0.78rem; font-weight:600; }
.badge-count { background:#21262d; color:#8b949e; padding:2px 8px; border-radius:12px; font-size:0.78rem; margin-left:8px; }
.url-link    { color:#60a5fa; text-decoration:none; font-weight:600; }
.url-link:hover { text-decoration:underline; }
</style>
