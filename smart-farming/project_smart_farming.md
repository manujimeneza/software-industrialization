# Smart Farming — Análisis del Proyecto

## Estructura

```
smart-farming/
├── apps/
│   ├── smart-farming-app/        # Frontend React principal
│   └── smart-farming-app-e2e/   # Tests E2E Playwright
```

**Tipo:** Monorepo gestionado con **Nx 22.6.0**

---

## Stack tecnológico

| Capa            | Tecnología                               |
|-----------------|------------------------------------------|
| UI              | React 19 + React Router DOM 6            |
| Build           | Vite 7 + SWC (transpilación rápida)      |
| Lenguaje        | TypeScript 5.9 (strict mode)             |
| Tests unitarios | Vitest 4 + Testing Library               |
| Tests E2E       | Playwright 1.36 (Chromium/Firefox/WebKit)|
| Linting/formato | ESLint 9 + Prettier 3.6                  |
| Monorepo        | Nx 22.6                                  |

---

## Funcionalidades

- **Registro de agricultores** — formulario con: nombre, email, teléfono → POST `/api/agricultores`
- **Listado de agricultores** — carga desde backend → GET `/api/agricultores`
- **Backend:** `http://localhost:8080`

---

## Arquitectura de componentes

```
main.tsx (Entry Point)
└── BrowserRouter
    └── App
        ├── Formulario (form state: nombre, email, teléfono)
        │   └── handleSubmit → POST /api/agricultores
        └── Lista (agricultores state)
            └── Cards por agricultor (useEffect → GET /api/agricultores)
```

**Gestión de estado:** local con `useState` + `useEffect` (sin Redux ni Context).

---

## Decisiones de diseño

- **CSS Modules** (`app.module.css`) para estilos encapsulados
- **Paleta verde agrícola:** #1a3a2a, #2d6a4f, #52b788
- **Tipografía Georgia** (serif)
- **Error handling silencioso:** `catch(() => console.log('Backend no disponible'))`

---

## Archivos críticos

| Archivo | Propósito |
|---------|-----------|
| `apps/smart-farming-app/src/app/app.tsx` | Componente principal con lógica y API calls |
| `apps/smart-farming-app/src/app/app.module.css` | Estilos con variables CSS |
| `apps/smart-farming-app/src/main.tsx` | Entry point, monta BrowserRouter |
| `apps/smart-farming-app/vite.config.ts` | Configuración del dev server |
| `nx.json` | Configuración del workspace Nx |

---

## Comandos

```bash
npx nx serve smart-farming-app     # Dev server en puerto 4200
npx nx test smart-farming-app      # Tests unitarios con Vitest
npx nx e2e smart-farming-app-e2e   # Tests E2E con Playwright
```
