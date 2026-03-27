import { useState, useEffect } from 'react';
import styles from './app.module.css';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, PieChart, Pie, Cell } from 'recharts';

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

type Tab =  'reportes' | 'dashboards' | 'diagnosticos';

export function App() {
  const [tab, setTab] = useState<Tab>('reportes');

  const [formReporte, setFormReporte] = useState({ titulo: '', descripcion: '', formato: '', urlArchivo: '' });
  const [reportes, setReportes] = useState<Reporte[]>([]);

  const [formDashboard, setFormDashboard] = useState({ nombre: '', urlVisualizacion: '', periodo: '', indicadores: '' });
  const [dashboards, setDashboards] = useState<DashBoard[]>([]);

  const [formDiagnostico, setFormDiagnostico] = useState({ titulo: '', conclusion: '', causaRaiz: '', recomendacion: '' });
  const [diagnosticos, setDiagnosticos] = useState<Diagnostico[]>([]);

  useEffect(() => {
    fetch('http://localhost:8080/api/reportes').then(r => r.json()).then(setReportes).catch(() => {});
    fetch('http://localhost:8080/api/dashboards').then(r => r.json()).then(setDashboards).catch(() => {});
    fetch('http://localhost:8080/api/diagnosticos').then(r => r.json()).then(setDiagnosticos).catch(() => {});
  }, []);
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
      <div className={styles.headerContent}>
        <div className={styles.headerTag}>🌱 Plataforma Agrícola</div>
        <h1>Smart <span>Farming</span></h1>
        <p>Siempre verde · Siempre natural · Siempre vida</p>
      </div>
    </div>

    <div className={styles.tabs}>
      {(['reportes', 'dashboards', 'diagnosticos'] as Tab[]).map(t => (
        <button
          key={t}
          className={`${styles.tab} ${tab === t ? styles.tabActive : ''}`}
          onClick={() => setTab(t)}>
          {t.charAt(0).toUpperCase() + t.slice(1)}
        </button>
      ))}
    </div>

    <div className={styles.content}>


      {/* REPORTES — Historia Carolina */}
      {tab === 'reportes' && (
        <div className={styles.grid}>
          <div className={styles.formCard}>
            <h2>Nuevo Reporte</h2>
            <p className={styles.formSubtitle}>Historia de Usuario — Carolina · Generación de reportes de producción.</p>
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
            <button className={styles.btnPrimary} onClick={submitReporte}>+ Generar Reporte</button>
          </div>

          <div className={styles.lista}>
            <h2>Reportes <span className={styles.listaCount}>{reportes.length}</span></h2>
            {reportes.length === 0
              ? <div className={styles.emptyState}><p>No hay reportes generados aún.</p></div>
              : reportes.map((r, i) => (
                <div key={i} className={styles.card}>
                  <strong>{r.titulo}</strong>
                  <div className={styles.cardMeta}>
                    <span>{r.descripcion}</span>
                    <span className={styles.cardTag}>{r.formato}</span>
                  </div>
                </div>
              ))
            }
          </div>
        </div>
      )}

      {/* DASHBOARDS — Historia Manuela */}
      {tab === 'dashboards' && (
        <>
          <div className={styles.grid}>
            <div className={styles.formCard}>
              <h2>Nuevo Dashboard</h2>
              <p className={styles.formSubtitle}>Historia de Usuario — Manuela · Análisis diagnóstico visual.</p>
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
              <button className={styles.btnPrimary} onClick={submitDashboard}>+ Crear Dashboard</button>
            </div>

            <div className={styles.lista}>
              <h2>Dashboards <span className={styles.listaCount}>{dashboards.length}</span></h2>
              {dashboards.length === 0
                ? <div className={styles.emptyState}><p>No hay dashboards creados aún.</p></div>
                : dashboards.map((d, i) => (
                  <div key={i} className={styles.card}>
                    <strong>{d.nombre}</strong>
                    <div className={styles.cardMeta}>
                      <span className={styles.cardTag}>{d.periodo}</span>
                      <span>{d.indicadores}</span>
                    </div>
                  </div>
                ))
              }
            </div>
          </div>

          {dashboards.length > 0 && (
            <div className={styles.chartsContainer} style={{marginTop: '32px'}}>
              <div className={styles.chartCard}>
                <h3>Dashboards por Período</h3>
                <ResponsiveContainer width="100%" height={250}>
                  <BarChart data={dashboards.map(d => ({ name: d.periodo || 'Sin período', valor: 1 }))}>
                    <CartesianGrid strokeDasharray="3 3" stroke="#e0e8e2" />
                    <XAxis dataKey="name" stroke="#6b8f74" tick={{ fontSize: 12 }} />
                    <YAxis stroke="#6b8f74" tick={{ fontSize: 12 }} />
                    <Tooltip contentStyle={{ backgroundColor: '#fff', border: '1px solid #52b788', borderRadius: '8px', color: '#1a2e1f' }} />
                    <Bar dataKey="valor" fill="#52b788" radius={[6, 6, 0, 0]} />
                  </BarChart>
                </ResponsiveContainer>
              </div>

              <div className={styles.chartCard}>
                <h3>Distribución de Indicadores</h3>
                <ResponsiveContainer width="100%" height={250}>
                  <PieChart>
                    <Pie data={dashboards.map((d, i) => ({ name: d.nombre || `Dashboard ${i+1}`, value: 1 }))}
                      cx="50%" cy="50%" outerRadius={90} dataKey="value"
                      label={({ name }) => name}>
                      {dashboards.map((_, i) => (
                        <Cell key={i} fill={['#52b788','#2d6a4f','#74c69d','#1a3a2a','#95d5b2'][i % 5]} />
                      ))}
                    </Pie>
                    <Tooltip contentStyle={{ backgroundColor: '#fff', border: '1px solid #52b788', borderRadius: '8px' }} />
                  </PieChart>
                </ResponsiveContainer>
              </div>
            </div>
          )}
        </>
      )}

      {/* DIAGNÓSTICOS — Historia Wilfer */}
      {tab === 'diagnosticos' && (
        <div className={styles.grid}>
          <div className={styles.formCard}>
            <h2>Nuevo Diagnóstico</h2>
            <p className={styles.formSubtitle}>Historia de Usuario — Wilfer · Análisis predictivo de producción.</p>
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
            <button className={styles.btnPrimary} onClick={submitDiagnostico}>+ Registrar Diagnóstico</button>
          </div>

          <div className={styles.lista}>
            <h2>Diagnósticos <span className={styles.listaCount}>{diagnosticos.length}</span></h2>
            {diagnosticos.length === 0
              ? <div className={styles.emptyState}><p>No hay diagnósticos registrados aún.</p></div>
              : diagnosticos.map((d, i) => (
                <div key={i} className={styles.card}>
                  <strong>{d.titulo}</strong>
                  <div className={styles.cardMeta}>
                    <span>{d.causaRaiz}</span>
                    <span>{d.conclusion}</span>
                  </div>
                </div>
              ))
            }
          </div>
        </div>
      )}

    </div>
  </div>
);
}

export default App;