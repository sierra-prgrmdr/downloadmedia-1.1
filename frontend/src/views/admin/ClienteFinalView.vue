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
      <h1 class="page-title">👥 Gestión de Clientes Finales</h1>

      <div class="card">
        <p class="card-title">{{ modoEdicion ? '✏️ Actualizar Cliente Final' : '➕ Registrar Cliente Final' }}</p>
        <div class="form-grid">
          <div class="field"><label>Código</label><input v-model="form.codigo" placeholder="Ej: CF-001" /></div>
          <div class="field"><label>Nombre</label><input v-model="form.nombre" placeholder="Nombre" /></div>
          <div class="field"><label>Apellido</label><input v-model="form.apellido" placeholder="Apellido" /></div>
          <div class="field"><label>Dirección</label><input v-model="form.direccion" placeholder="Dirección" /></div>
          <div class="field"><label>Teléfono</label><input v-model="form.telefono" placeholder="Teléfono" /></div>
          <div class="field"><label>Correo</label><input v-model="form.correo" placeholder="correo@ejemplo.com" /></div>
          <div class="field"><label>Username</label><input v-model="form.username" placeholder="usuario único" /></div>
          <div class="field"><label>Contraseña</label><input v-model="form.password" type="password" placeholder="••••••••" /></div>
          <div class="field field-full">
            <label>Cliente Directo (fotógrafo asignado)</label>
            <select v-model="form.clienteDirectoId">
              <option value="" disabled>-- Seleccionar Cliente Directo --</option>
              <option v-for="cd in clientesDirectos" :key="cd.id" :value="cd.id">
                {{ cd.nombre }} — {{ cd.identificacion }}
              </option>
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
          <h2>Lista de Clientes Finales <span class="badge-count">{{ lista.length }}</span></h2>
          <button class="btn btn-secondary btn-sm" @click="cargar">↻ Refrescar</button>
        </div>
        <table>
          <thead>
            <tr><th>ID</th><th>Código</th><th>Nombre</th><th>Teléfono</th><th>Correo</th><th>Username</th><th>Fotógrafo</th><th>Acciones</th></tr>
          </thead>
          <tbody>
            <tr v-if="lista.length === 0"><td colspan="8" class="empty-row">No hay clientes finales registrados</td></tr>
            <tr v-for="c in lista" :key="c.id">
              <td><span class="id-badge">{{ c.id }}</span></td>
              <td>{{ c.codigo }}</td>
              <td><strong>{{ c.nombre }} {{ c.apellido }}</strong></td>
              <td>{{ c.telefono }}</td>
              <td>{{ c.correo }}</td>
              <td><span class="username-badge">{{ c.username }}</span></td>
              <td>{{ c.clienteDirecto?.nombre }}</td>
              <td class="acciones">
                <button class="btn btn-warning btn-sm" @click="editar(c)">Editar</button>
                <button class="btn btn-danger  btn-sm" @click="eliminar(c.id)">Eliminar</button>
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
import clienteFinalService   from '../../services/clienteFinalService'
import clienteDirectoService from '../../services/clienteDirectoService'
export default {
  name: 'ClienteFinalView',
  data() {
    return {
      lista: [], clientesDirectos: [],
      form: { id:null, codigo:'', nombre:'', apellido:'', direccion:'', telefono:'', correo:'', username:'', password:'', clienteDirectoId:'' },
      msg: null
    }
  },
  computed: { modoEdicion() { return this.form.id !== null } },
  mounted() { this.cargar(); this.cargarCD() },
  methods: {
    async cargar() {
      try { this.lista = (await clienteFinalService.listar()).data }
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
        await axios.post('/api/clientes-finales', this.payload())
        this.mostrar('Cliente final registrado ✔', 'msg-exito')
        this.limpiar(); this.cargar()
      } catch (e) { this.mostrar(e.response?.data || 'Error al guardar', 'msg-error') }
    },
    async actualizar() {
      try {
        await axios.put(`/api/clientes-finales/${this.form.id}`, this.payload())
        this.mostrar('Actualizado ✔', 'msg-exito')
        this.limpiar(); this.cargar()
      } catch (e) { this.mostrar(e.response?.data || 'Error al actualizar', 'msg-error') }
    },
    async eliminar(id) {
      if (!confirm('¿Eliminar este cliente final?')) return
      try { await clienteFinalService.eliminar(id); this.mostrar('Eliminado ✔', 'msg-exito'); this.cargar() }
      catch (e) { this.mostrar(e.response?.data || 'Error', 'msg-error') }
    },
    editar(c) { this.form = { ...c, password:'', clienteDirectoId: c.clienteDirecto?.id } },
    limpiar()  { this.form = { id:null, codigo:'', nombre:'', apellido:'', direccion:'', telefono:'', correo:'', username:'', password:'', clienteDirectoId:'' } },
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
.id-badge       { background:#21262d; color:#8b949e; padding:2px 8px; border-radius:4px; font-size:0.8rem; }
.username-badge { background:rgba(37,99,235,.15); color:#60a5fa; padding:3px 8px; border-radius:4px; font-size:0.8rem; }
.badge-count    { background:#21262d; color:#8b949e; padding:2px 8px; border-radius:12px; font-size:0.78rem; margin-left:8px; }
</style>
