# Frontend - Gestion de Personas (Angular)

## Requisitos
- Node.js 20+
- npm 10+
- Angular CLI 19+

## Instalacion
```bash
cd frontend_gutierrez
npm install
```

## Ejecucion
```bash
ng serve
```
La aplicacion estara disponible en: `http://localhost:4200`

## Funcionalidades
- **Listado de personas**: Muestra todas las personas registradas en la base de datos
- **Crear persona**: Formulario para agregar una nueva persona
- **Editar persona**: Formulario pre-cargado con los datos actuales para modificar
- **Eliminar persona**: Boton para eliminar con confirmacion

## Estructura del proyecto
```
src/app/
  models/         - Interfaces (Person, ApiResponse)
  services/       - Servicio HTTP para comunicacion con el backend
  components/
    person-list/  - Componente de listado de personas
    person-form/  - Componente de formulario crear/editar
```

## Nota
El backend debe estar corriendo en `http://localhost:8080` antes de usar el frontend.
