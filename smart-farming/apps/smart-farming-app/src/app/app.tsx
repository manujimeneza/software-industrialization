import { useState, useEffect } from 'react';
import styles from './app.module.css';

interface Agricultor {
  id?: number;
  nombre: string;
  email: string;
  telefono: string;
}

interface Reporte {
  id?: number;
  titulo: string;
  descripcion: string;
  formato: string;
  urlArchivo: string;
}

interface DashBoard {
  id?: number;
  nombre: string;
  urlVisualizacion: string;
  periodo: string;
  indicadores: string;
}

interface Diagnostico {
  id?: number;
  titulo: string;
  conclusion: string;
  causaRaiz: string;
  recomendacion: string;
}

type Tab = 'agricultores' | 'reportes' | 'dashboards' | 'diagnosticos';

export function App() {
  const [tab, setTab] = useState<Tab>('agricultores');

  const [formAgricultor, setFormAgricultor] = useState({ nombre: '', email: '', telefono: '' });
  const [agricultores, setAgricultores] = useState<Agricultor[]>([]);

  const [formReporte, setFormReporte] = useState({ titulo: '', descripcion: '', formato: '', urlArchivo: '' });
  const [reportes, setReportes] = useState<Reporte[]>([]);

  const [formDashboard, setFormDashboard] = useState({ nombre: '', urlVisualizacion: '', periodo: '', indicadores: '' });
  const [dashboards, setDashboards] = useState<DashBoard[]>([]);

  const [formDiagnostico, setFormDiagnostico] = useState({ titulo: '', conclusion: '', causaRaiz: '', recomendacion: '' });
  const [diagnosticos, setDiagnosticos] = useState<Diagnostico[]>([]);

  useEffect(() => {
    fetch('http://localhost:8080/api/agricultores').then(r => r.json()).then(setAgricultores).catch(() => {});
    fetch('http://localhost:8080/api/reportes').then(r => r.json()).then(setReportes).catch(() => {});
    fetch('http://localhost:8080/api/dashboards').then(r => r.json()).then(setDashboards).catch(() => {});
    fetch('http://localhost:8080/api/diagnosticos').then(r => r.json()).then(setDiagnosticos).catch(() => {});
  }, []);

  const submitAgricultor = async () => {
    const res = await fetch('http://localhost:8080/api/agricultores', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(formAgricultor) });
    setAgricultores([...agricultores, await res.json()]);
    setFormAgricultor({ nombre: '', email: '', telefono: '' });
  };

  const submitReporte = async () => {
    const res = await fetch('http://localhost:8080/api/reportes', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(formReporte) });
    setReportes([...reportes, await res.json()]);
    setFormReporte({ titulo: '', descripcion: '', formato: '', urlArchivo: '' });
  };

  const submitDashboard = async () => {
    const res = await fetch('http://localhost:8080/api/dashboards', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(formDashboard) });
    setDashboards([...dashboards, await res.json()]);
    setFormDashboard({ nombre: '', urlVisualizacion: '', periodo: '', indicadores: '' });
  };

  const submitDiagnostico = async () => {
    const res = await fetch('http://localhost:8080/api/diagnosticos', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(formDiagnostico) });
    setDiagnosticos([...diagnosticos, await res.json()]);
    setFormDiagnostico({ titulo: '', conclusion: '', causaRaiz: '', recomendacion: '' });
  };

  return (
    <div className={styles.container}>
      <div className={styles.header}>
        <h1>Smart Farming</h1>
        <p>Siempre verde · Siempre natural · Siempre vida</p>
      </div>

      {/* Navegación por pestañas */}
      <div className={styles.tabs}>
        {(['agricultores', 'reportes', 'dashboards', 'diagnosticos'] as Tab[]).map(t => (
          <button
            key={t}
            className={`${styles.tab} ${tab === t ? styles.tabActive : ''}`}
            onClick={() => setTab(t)}>
            {t.charAt(0).toUpperCase() + t.slice(1)}
          </button>
        ))}
      </div>

      {/* AGRICULTORES */}
      {tab === 'agricultores' && (
        <>
          <div className={styles.formCard}>
            <h2>Registrar Agricultor</h2>
            <div className={styles.formGroup}>
              <label>Nombre</label>
              <input value={formAgricultor.nombre} onChange={e => setFormAgricultor({...formAgricultor, nombre: e.target.value})} placeholder="Nombre completo" />
            </div>
            <div className={styles.formGroup}>
              <label>Email</label>
              <input value={formAgricultor.email} onChange={e => setFormAgricultor({...formAgricultor, email: e.target.value})} placeholder="correo@ejemplo.com" />
            </div>
            <div className={styles.formGroup}>
              <label>Teléfono</label>
              <input value={formAgricultor.telefono} onChange={e => setFormAgricultor({...formAgricultor, telefono: e.target.value})} placeholder="+57 300 000 0000" />
            </div>
            <button className={styles.btnPrimary} onClick={submitAgricultor}>Registrar</button>
          </div>
          <div className={styles.lista}>
            <h2>Agricultores Registrados</h2>
            {agricultores.map((a, i) => (
              <div key={i} className={styles.card}>
                <strong>{a.nombre}</strong>
                {a.email} · {a.telefono}
              </div>
            ))}
          </div>
        </>
      )}

      {/* REPORTES — Historia Carolina */}
      {tab === 'reportes' && (
        <>
          <div className={styles.formCard}>
            <h2>Nuevo Reporte — Historia Carolina</h2>
            <div className={styles.formGroup}>
              <label>Título</label>
              <input value={formReporte.titulo} onChange={e => setFormReporte({...formReporte, titulo: e.target.value})} placeholder="Título del reporte" />
            </div>
            <div className={styles.formGroup}>
              <label>Descripción</label>
              <input value={formReporte.descripcion} onChange={e => setFormReporte({...formReporte, descripcion: e.target.value})} placeholder="Descripción del análisis" />
            </div>
            <div className={styles.formGroup}>
              <label>Formato</label>
              <input value={formReporte.formato} onChange={e => setFormReporte({...formReporte, formato: e.target.value})} placeholder="PDF / XLSX / PPTX" />
            </div>
            <div className={styles.formGroup}>
              <label>URL Archivo</label>
              <input value={formReporte.urlArchivo} onChange={e => setFormReporte({...formReporte, urlArchivo: e.target.value})} placeholder="https://..." />
            </div>
            <button className={styles.btnPrimary} onClick={submitReporte}>Generar Reporte</button>
          </div>
          <div className={styles.lista}>
            <h2>Reportes Generados</h2>
            {reportes.map((r, i) => (
              <div key={i} className={styles.card}>
                <strong>{r.titulo}</strong>
                {r.descripcion} · {r.formato}
              </div>
            ))}
          </div>
        </>
      )}

      {/* DASHBOARDS — Historia Manuela */}
      {tab === 'dashboards' && (
        <>
          <div className={styles.formCard}>
            <h2>Nuevo Dashboard — Historia Manuela</h2>
            <div className={styles.formGroup}>
              <label>Nombre</label>
              <input value={formDashboard.nombre} onChange={e => setFormDashboard({...formDashboard, nombre: e.target.value})} placeholder="Nombre del dashboard" />
            </div>
            <div className={styles.formGroup}>
              <label>Período</label>
              <input value={formDashboard.periodo} onChange={e => setFormDashboard({...formDashboard, periodo: e.target.value})} placeholder="2024-Q1" />
            </div>
            <div className={styles.formGroup}>
              <label>Indicadores</label>
              <input value={formDashboard.indicadores} onChange={e => setFormDashboard({...formDashboard, indicadores: e.target.value})} placeholder="Producción, Costos, Rendimiento" />
            </div>
            <div className={styles.formGroup}>
              <label>URL Visualización</label>
              <input value={formDashboard.urlVisualizacion} onChange={e => setFormDashboard({...formDashboard, urlVisualizacion: e.target.value})} placeholder="https://..." />
            </div>
            <button className={styles.btnPrimary} onClick={submitDashboard}>Crear Dashboard</button>
          </div>
          <div className={styles.lista}>
            <h2>Dashboards Creados</h2>
            {dashboards.map((d, i) => (
              <div key={i} className={styles.card}>
                <strong>{d.nombre}</strong>
                {d.periodo} · {d.indicadores}
              </div>
            ))}
          </div>
        </>
      )}

      {/* DIAGNÓSTICOS — Historia Wilfer */}
      {tab === 'diagnosticos' && (
        <>
          <div className={styles.formCard}>
            <h2>Nuevo Diagnóstico — Historia Wilfer</h2>
            <div className={styles.formGroup}>
              <label>Título</label>
              <input value={formDiagnostico.titulo} onChange={e => setFormDiagnostico({...formDiagnostico, titulo: e.target.value})} placeholder="Título del diagnóstico" />
            </div>
            <div className={styles.formGroup}>
              <label>Causa Raíz</label>
              <input value={formDiagnostico.causaRaiz} onChange={e => setFormDiagnostico({...formDiagnostico, causaRaiz: e.target.value})} placeholder="Causa identificada" />
            </div>
            <div className={styles.formGroup}>
              <label>Conclusión</label>
              <input value={formDiagnostico.conclusion} onChange={e => setFormDiagnostico({...formDiagnostico, conclusion: e.target.value})} placeholder="Conclusión del análisis" />
            </div>
            <div className={styles.formGroup}>
              <label>Recomendación</label>
              <input value={formDiagnostico.recomendacion} onChange={e => setFormDiagnostico({...formDiagnostico, recomendacion: e.target.value})} placeholder="Acción recomendada" />
            </div>
            <button className={styles.btnPrimary} onClick={submitDiagnostico}>Registrar Diagnóstico</button>
          </div>
          <div className={styles.lista}>
            <h2>Diagnósticos Registrados</h2>
            {diagnosticos.map((d, i) => (
              <div key={i} className={styles.card}>
                <strong>{d.titulo}</strong>
                {d.causaRaiz} · {d.conclusion}
              </div>
            ))}
          </div>
        </>
      )}
    </div>
  );
}

export default App;