<template>
  <div class="login-page">
    <div class="login-box">

      <div class="login-brand">
        <span class="brand-icon">📷</span>
        <h1>Download Media UHD</h1>
        <p>Plataforma de contenido multimedia profesional</p>
      </div>

      <div class="tabs">
        <button :class="['tab', { active: vista === 'login' }]"    @click="vista = 'login'">Iniciar Sesión</button>
        <button :class="['tab', { active: vista === 'registro' }]" @click="vista = 'registro'">Registrarse</button>
      </div>

      <!-- LOGIN -->
      <div v-if="vista === 'login'" class="form-wrap">
        <div class="field">
          <label>Usuario</label>
          <input v-model="login.username" placeholder="Tu nombre de usuario" @keyup.enter="iniciarSesion" />
        </div>
        <div class="field">
          <label>Contraseña</label>
          <input v-model="login.password" type="password" placeholder="••••••••" @keyup.enter="iniciarSesion" />
        </div>
        <button class="btn-submit" @click="iniciarSesion" :disabled="cargando">
          {{ cargando ? 'Ingresando...' : 'Ingresar' }}
        </button>
      </div>

      <!-- REGISTRO -->
      <div v-if="vista === 'registro'" class="form-wrap">
        <div class="form-2col">
          <div class="field">
            <label>Nombre completo</label>
            <input v-model="reg.nombre" placeholder="Ej: Carlos Vega" />
          </div>
          <div class="field">
            <label>Identificación / NIT</label>
            <input v-model="reg.identificacion" placeholder="Ej: 900123456" />
          </div>
          <div class="field">
            <label>Correo electrónico</label>
            <input v-model="reg.correo" placeholder="correo@ejemplo.com" />
          </div>
          <div class="field">
            <label>Teléfono</label>
            <input v-model="reg.telefono" placeholder="Ej: 3001234567" />
          </div>
          <div class="field">
            <label>Nombre de usuario</label>
            <input v-model="reg.username" placeholder="usuario único" />
          </div>
          <div class="field">
            <label>Contraseña</label>
            <input v-model="reg.password" type="password" placeholder="••••••••" />
          </div>
        </div>
        <button class="btn-submit" @click="registrar" :disabled="cargando">
          {{ cargando ? 'Registrando...' : 'Crear cuenta' }}
        </button>
      </div>

      <div v-if="mensaje" :class="['alerta', tipoMensaje]">{{ mensaje }}</div>

    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'LoginView',
  data() {
    return {
      vista: 'login',
      login: { username: '', password: '' },
      reg:   { nombre: '', identificacion: '', correo: '', telefono: '', username: '', password: '' },
      mensaje: '', tipoMensaje: '', cargando: false
    }
  },
  methods: {
    async iniciarSesion() {
      if (!this.login.username || !this.login.password) {
        return this.mostrar('Completa usuario y contraseña', 'error')
      }
      this.cargando = true
      try {
        const { data } = await axios.post('/api/login', this.login)
        this.mostrar(`Bienvenido, ${data.nombre} ✔`, 'exito')
        setTimeout(() => this.$router.push(data.rol === 'ADMIN' ? '/admin' : '/cliente'), 900)
      } catch (e) {
        this.mostrar(e.response?.data?.mensaje || 'Credenciales incorrectas', 'error')
      } finally { this.cargando = false }
    },
    async registrar() {
      const { nombre, identificacion, correo, username, password } = this.reg
      if (!nombre || !identificacion || !correo || !username || !password)
        return this.mostrar('Completa todos los campos obligatorios', 'error')
      this.cargando = true
      try {
        await axios.post('/api/clientes-directos', this.reg)
        this.mostrar('¡Cuenta creada! Ya puedes iniciar sesión.', 'exito')
        this.reg = { nombre: '', identificacion: '', correo: '', telefono: '', username: '', password: '' }
        setTimeout(() => { this.vista = 'login' }, 2000)
      } catch (e) {
        this.mostrar(e.response?.data || 'Error al registrar', 'error')
      } finally { this.cargando = false }
    },
    mostrar(texto, tipo) {
      this.mensaje = texto; this.tipoMensaje = tipo
      setTimeout(() => { this.mensaje = '' }, 4000)
    }
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: #0d1117;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-box {
  background: #161b22;
  border: 1px solid #30363d;
  border-radius: 12px;
  padding: 40px 36px;
  width: 100%;
  max-width: 480px;
}

.login-brand {
  text-align: center;
  margin-bottom: 28px;
}

.brand-icon { font-size: 2.6rem; display: block; margin-bottom: 10px; }

h1 { font-size: 1.3rem; font-weight: 700; color: #e6edf3; margin-bottom: 5px; }

p { color: #8b949e; font-size: 0.85rem; }

/* Tabs */
.tabs {
  display: flex;
  border-bottom: 1px solid #30363d;
  margin-bottom: 24px;
}

.tab {
  flex: 1;
  padding: 10px;
  background: none;
  border: none;
  border-bottom: 2px solid transparent;
  color: #8b949e;
  font-size: 0.875rem;
  font-weight: 600;
  cursor: pointer;
  margin-bottom: -1px;
  transition: all 0.2s;
}

.tab.active { color: #2563eb; border-bottom-color: #2563eb; }
.tab:hover:not(.active) { color: #e6edf3; }

/* Form */
.form-wrap { display: flex; flex-direction: column; gap: 16px; }

.form-2col { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }

.field { display: flex; flex-direction: column; gap: 6px; }

label { font-size: 0.8rem; font-weight: 600; color: #8b949e; }

.btn-submit {
  background: #2563eb;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 12px;
  font-size: 0.9rem;
  font-weight: 700;
  cursor: pointer;
  width: 100%;
  transition: background 0.2s;
}
.btn-submit:hover:not(:disabled) { background: #1d4ed8; }
.btn-submit:disabled { opacity: 0.5; cursor: not-allowed; }

.alerta {
  margin-top: 14px;
  padding: 10px 14px;
  border-radius: 6px;
  font-size: 0.85rem;
  font-weight: 600;
}

.exito { background: rgba(35,134,54,.15); border: 1px solid #238636; color: #3fb950; }
.error { background: rgba(218,54,51,.15); border: 1px solid #da3633; color: #f85149; }
</style>
