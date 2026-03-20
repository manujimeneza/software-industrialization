import { useState, useEffect } from 'react';
import styles from './app.module.css';

interface Agricultor {
  id?: number;
  nombre: string;
  email: string;
  telefono: string;
}

export function App() {
  const [form, setForm] = useState({ nombre: '', email: '', telefono: '' });
  const [agricultores, setAgricultores] = useState<Agricultor[]>([]);

  useEffect(() => {
    fetch('http://localhost:8080/api/agricultores')
      .then(res => res.json())
      .then(data => setAgricultores(data))
      .catch(() => console.log('Backend no disponible'));
  }, []);

  const handleSubmit = async () => {
    const res = await fetch('http://localhost:8080/api/agricultores', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form)
    });
    const nuevo = await res.json();
    setAgricultores([...agricultores, nuevo]);
    setForm({ nombre: '', email: '', telefono: '' });
  };

  return (
    <div className={styles.container}>
      <div className={styles.header}>
        <h1>Smart Farming</h1>
        <p>Siempre verde · Siempre natural · Siempre vida</p>
      </div>

      <div className={styles.formCard}>
        <h2>Registrar Agricultor</h2>
        <div className={styles.formGroup}>
          <label>Nombre</label>
          <input
            value={form.nombre}
            onChange={e => setForm({...form, nombre: e.target.value})}
            placeholder="Nombre completo" />
        </div>
        <div className={styles.formGroup}>
          <label>Email</label>
          <input
            value={form.email}
            onChange={e => setForm({...form, email: e.target.value})}
            placeholder="correo@ejemplo.com" />
        </div>
        <div className={styles.formGroup}>
          <label>Teléfono</label>
          <input
            value={form.telefono}
            onChange={e => setForm({...form, telefono: e.target.value})}
            placeholder="+57 300 000 0000" />
        </div>
        <button className={styles.btnPrimary} onClick={handleSubmit}>
          Registrar
        </button>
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
    </div>
  );
}

export default App;