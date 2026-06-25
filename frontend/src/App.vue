<template>
  <router-view />
</template>

<style>
*, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

body {
  font-family: 'Segoe UI', Arial, sans-serif;
  background: #0d1117;
  color: #e6edf3;
}

/* ── Variables de color ─────────────────── */
:root {
  --bg-base:    #0d1117;
  --bg-card:    #161b22;
  --bg-hover:   #1c2128;
  --border:     #30363d;
  --text:       #e6edf3;
  --text-muted: #8b949e;
  --accent:     #2563eb;
  --accent-hover:#1d4ed8;
  --green:      #238636;
  --red:        #da3633;
  --yellow:     #d29922;
}

/* ── Botones ────────────────────────────── */
.btn {
  padding: 8px 18px;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 0.875rem;
  font-weight: 600;
  transition: all 0.2s;
  text-decoration: none;
  display: inline-block;
}
.btn:hover { opacity: 0.88; }
.btn-primary   { background: var(--accent);  color: #fff; }
.btn-success   { background: var(--green);   color: #fff; }
.btn-danger    { background: var(--red);     color: #fff; }
.btn-warning   { background: var(--yellow);  color: #0d1117; }
.btn-secondary { background: #30363d;        color: var(--text); }
.btn-sm        { padding: 5px 12px; font-size: 0.8rem; }
.btn:disabled  { opacity: 0.4; cursor: not-allowed; }

/* ── Cards ──────────────────────────────── */
.card {
  background: var(--bg-card);
  border: 1px solid var(--border);
  border-radius: 10px;
  padding: 24px;
  margin-bottom: 20px;
}

/* ── Inputs ─────────────────────────────── */
input, select, textarea {
  background: var(--bg-base);
  border: 1px solid var(--border);
  border-radius: 6px;
  color: var(--text);
  padding: 9px 13px;
  font-size: 0.875rem;
  width: 100%;
  transition: border-color 0.2s;
}
input:focus, select:focus { outline: none; border-color: var(--accent); }
input::placeholder { color: var(--text-muted); }
select option { background: var(--bg-card); }

/* ── Tabla ──────────────────────────────── */
table { width: 100%; border-collapse: collapse; }
th {
  background: var(--bg-hover);
  color: var(--text-muted);
  padding: 10px 14px;
  text-align: left;
  font-size: 0.78rem;
  text-transform: uppercase;
  letter-spacing: 0.05em;
  border-bottom: 1px solid var(--border);
}
td {
  padding: 12px 14px;
  border-bottom: 1px solid var(--border);
  font-size: 0.875rem;
  color: var(--text);
}
tr:hover td { background: var(--bg-hover); }

/* ── Mensajes ───────────────────────────── */
.msg-exito {
  background: rgba(35,134,54,0.15);
  border: 1px solid var(--green);
  color: #3fb950;
  padding: 10px 14px;
  border-radius: 6px;
  font-size: 0.875rem;
  margin-top: 12px;
}
.msg-error {
  background: rgba(218,54,51,0.15);
  border: 1px solid var(--red);
  color: #f85149;
  padding: 10px 14px;
  border-radius: 6px;
  font-size: 0.875rem;
  margin-top: 12px;
}

/* ── Layout admin ───────────────────────── */
.admin-layout { display: flex; min-height: 100vh; }

.sidebar {
  width: 240px;
  background: var(--bg-card);
  border-right: 1px solid var(--border);
  display: flex;
  flex-direction: column;
  position: fixed;
  height: 100vh;
  overflow-y: auto;
}

.sidebar-logo {
  padding: 20px;
  font-size: 1rem;
  font-weight: 700;
  color: var(--text);
  border-bottom: 1px solid var(--border);
  display: flex;
  align-items: center;
  gap: 10px;
}

.sidebar-logo .logo-icon { font-size: 1.3rem; }

.sidebar-nav { flex: 1; padding: 12px 0; }

.sidebar-nav a {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 20px;
  color: var(--text-muted);
  text-decoration: none;
  font-size: 0.875rem;
  border-radius: 6px;
  margin: 2px 8px;
  transition: all 0.15s;
}

.sidebar-nav a:hover { background: var(--bg-hover); color: var(--text); }

.sidebar-nav a.router-link-active {
  background: rgba(37,99,235,0.15);
  color: #60a5fa;
}

.sidebar-footer {
  padding: 16px 20px;
  border-top: 1px solid var(--border);
}

.sidebar-footer a {
  color: var(--text-muted);
  text-decoration: none;
  font-size: 0.85rem;
  display: flex;
  align-items: center;
  gap: 8px;
}

.sidebar-footer a:hover { color: var(--red); }

.main-panel {
  margin-left: 240px;
  flex: 1;
  padding: 28px 32px;
  min-height: 100vh;
}

.page-title {
  font-size: 1.4rem;
  font-weight: 700;
  color: var(--text);
  margin-bottom: 24px;
}

.tabla-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.tabla-header h2 { font-size: 1rem; color: var(--text); }

.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; margin: 16px 0; }
.form-grid-3 { display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 12px; margin: 16px 0; }
.form-botones { display: flex; gap: 10px; margin-top: 4px; }

.card-title { font-size: 1rem; font-weight: 600; color: var(--text); margin-bottom: 16px; }
</style>
