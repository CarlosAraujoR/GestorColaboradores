# 📚 Documentación de API - Sistema de Gestión de Colaboradores

## 🔐 Autenticación

Todos los endpoints `/api/**` requieren autenticación mediante JWT Token.

### **POST** `/auth/login`
Inicia sesión y obtiene un token JWT.

**Request Body:**
```json
{
  "username": "admin",
  "password": "12345"
}
```

**Response (200 OK):**
```json
"eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTcwMD..."
```

**Uso del Token:**
Incluir en el header de todas las peticiones protegidas:
```
Authorization: Bearer <token>
```

---

## 👥 Colaboradores

### **GET** `/api/colaboradores`
Lista todos los colaboradores.

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Carlos",
    "apellido": "Araujo Rojas",
    "dni": "72468178",
    "telefono": "987654321",
    "email": "carlos.araujo@empresa.com",
    "fechaIngreso": "2023-01-15",
    "estado": "Activo",
    "urlFoto": null,
    "puesto": {
      "id": 1,
      "nombre": "Desarrollador Senior"
    },
    "sede": {
      "id": 1,
      "nombreSede": "Sede Lima"
    }
  }
]
```

---

### **GET** `/api/colaboradores/{id}`
Obtiene un colaborador por su ID.

**Response (200 OK):**
```json
{
  "id": 1,
  "nombre": "Carlos",
  "apellido": "Araujo Rojas",
  "dni": "72468178",
  "telefono": "987654321",
  "email": "carlos.araujo@empresa.com",
  "fechaIngreso": "2023-01-15",
  "estado": "Activo",
  "urlFoto": null,
  "puesto": { "id": 1, "nombre": "Desarrollador Senior" },
  "sede": { "id": 1, "nombreSede": "Sede Lima" }
}
```

---

### **GET** `/api/colaboradores/dni/{dni}`
Obtiene un colaborador por su DNI.

**Ejemplo:** `/api/colaboradores/dni/72468178`

---

### **GET** `/api/colaboradores/activos`
Lista solo los colaboradores con estado "Activo".

---

### **POST** `/api/colaboradores`
Crea un nuevo colaborador.

**Request Body:**
```json
{
  "nombre": "Joshua",
  "apellido": "Yllpa",
  "dni": "72345678",
  "telefono": "987654321",
  "email": "joshua@empresa.com",
  "fechaIngreso": "2024-11-19",
  "puesto": { "id": 2 },
  "sede": { "id": 1 }
}
```

**Response (201 Created):**
```json
{
  "id": 3,
  "nombre": "Joshua",
  "apellido": "Yllpa",
  "dni": "72345678",
  "telefono": "987654321",
  "email": "joshua@empresa.com",
  "fechaIngreso": "2024-11-19",
  "estado": "Activo",
  "urlFoto": null,
  "puesto": { "id": 2 },
  "sede": { "id": 1 }
}
```

---

### **PUT** `/api/colaboradores/{id}`
Actualiza un colaborador existente.

**Request Body:**
```json
{
  "nombre": "Joshua",
  "apellido": "Yllpa Martínez",
  "dni": "72345678",
  "telefono": "999888777",
  "email": "joshua.nuevo@empresa.com",
  "fechaIngreso": "2024-11-19",
  "estado": "Activo",
  "puesto": { "id": 3 },
  "sede": { "id": 2 }
}
```

**Response (200 OK):** Colaborador actualizado.

---

### **DELETE** `/api/colaboradores/{id}`
Elimina un colaborador.

**Response (204 No Content)**

---

## 🏢 Sedes

### **GET** `/api/sedes`
Lista todas las sedes.

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nombreSede": "Sede Lima",
    "ciudad": "Lima",
    "pais": "Perú",
    "direccion": "Av. Principal 123"
  },
  {
    "id": 2,
    "nombreSede": "Sede Piura",
    "ciudad": "Piura",
    "pais": "Perú",
    "direccion": "Calle Rosales 456"
  }
]
```

---

### **GET** `/api/sedes/{id}`
Obtiene una sede por ID.

---

### **POST** `/api/sedes`
Crea una nueva sede.

**Request Body:**
```json
{
  "nombreSede": "Sede Arequipa",
  "ciudad": "Arequipa",
  "pais": "Perú",
  "direccion": "Calle Bolognesi 789"
}
```

**Response (201 Created):** Sede creada.

---

### **PUT** `/api/sedes/{id}`
Actualiza una sede.

---

### **DELETE** `/api/sedes/{id}`
Elimina una sede.

**Response (204 No Content)**

---

## 🎯 Áreas

### **GET** `/api/areas`
Lista todas las áreas.

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Desarrollo",
    "descripcion": "Desarrollo de software y tecnología",
    "icono": "code",
    "color": "#6366F1"
  },
  {
    "id": 2,
    "nombre": "Recursos Humanos",
    "descripcion": "Gestión de personal y talento",
    "icono": "users",
    "color": "#F59E0B"
  }
]
```

---

### **GET** `/api/areas/{id}`
Obtiene un área por ID.

---

### **POST** `/api/areas`
Crea una nueva área.

**Request Body:**
```json
{
  "nombre": "Finanzas",
  "descripcion": "Gestión financiera y contable",
  "icono": "dollar-sign",
  "color": "#EF4444"
}
```

**Response (201 Created):** Área creada.

---

### **PUT** `/api/areas/{id}`
Actualiza un área.

---

### **DELETE** `/api/areas/{id}`
Elimina un área.

---

## 💼 Puestos

### **GET** `/api/puestos`
Lista todos los puestos.

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Desarrollador Senior",
    "descripcion": "Desarrollo de aplicaciones web y móviles",
    "area": {
      "id": 1,
      "nombre": "Desarrollo"
    }
  },
  {
    "id": 2,
    "nombre": "Desarrollador Junior",
    "descripcion": "Soporte en desarrollo",
    "area": {
      "id": 1,
      "nombre": "Desarrollo"
    }
  }
]
```

---

### **GET** `/api/puestos/{id}`
Obtiene un puesto por ID.

---

### **GET** `/api/puestos/area/{areaId}`
Lista todos los puestos de un área específica.

**Ejemplo:** `/api/puestos/area/1`

---

### **POST** `/api/puestos`
Crea un nuevo puesto.

**Request Body:**
```json
{
  "nombre": "Practicante de Desarrollo",
  "descripcion": "Prácticas en desarrollo de software",
  "area": { "id": 1 }
}
```

**Response (201 Created):** Puesto creado.

---

### **PUT** `/api/puestos/{id}`
Actualiza un puesto.

---

### **DELETE** `/api/puestos/{id}`
Elimina un puesto.

---

## 📊 Dashboard

### **GET** `/api/dashboard/metricas`
Obtiene métricas generales del sistema.

**Response (200 OK):**
```json
{
  "totalColaboradores": 248,
  "asistenciasHoy": 234,
  "totalAreas": 4,
  "totalSedes": 3
}
```

---

### **GET** `/api/dashboard/distribucion-areas`
Obtiene la distribución de colaboradores por área.

**Response (200 OK):**
```json
{
  "Desarrollo": 45,
  "Recursos Humanos": 18,
  "Finanzas": 32,
  "Operaciones": 12
}
```

---

### **GET** `/api/dashboard/distribucion-sedes`
Obtiene la distribución de colaboradores por sede.

**Response (200 OK):**
```json
{
  "Sede Lima": {
    "total": 150,
    "ciudad": "Lima"
  },
  "Sede Piura": {
    "total": 65,
    "ciudad": "Piura"
  },
  "Sede Arequipa": {
    "total": 33,
    "ciudad": "Arequipa"
  }
}
```

---

## ⚠️ Códigos de Estado HTTP

| Código | Descripción |
|--------|-------------|
| `200 OK` | Petición exitosa |
| `201 Created` | Recurso creado exitosamente |
| `204 No Content` | Recurso eliminado exitosamente |
| `400 Bad Request` | Datos inválidos en la petición |
| `401 Unauthorized` | Token inválido o expirado |
| `404 Not Found` | Recurso no encontrado |
| `500 Internal Server Error` | Error del servidor |

---

## 🔒 Seguridad

### **CORS**
El backend acepta peticiones desde cualquier origen (configurado para desarrollo).

### **JWT Token**
- **Expiración:** 1 hora
- **Header requerido:** `Authorization: Bearer <token>`
- **Secret Key:** Configurada en el backend

---

## 🌐 Base URL

**Desarrollo Local:**
```
http://localhost:8080
```

**Producción (si aplica):**
```
https://tu-dominio.com
```

---

## 📝 Notas Importantes

1. **Todos los endpoints `/api/**` requieren autenticación JWT**
2. El endpoint `/auth/login` es público
3. Los campos `id` son autogenerados por la base de datos
4. Las fechas deben enviarse en formato `YYYY-MM-DD`
5. El estado de un colaborador por defecto es `"Activo"` al crearlo
6. Al eliminar una sede/área/puesto, verifica que no tenga colaboradores asociados

---

## 🧪 Ejemplo de Uso Completo (JavaScript/Fetch)

```javascript
// 1. Login
const loginResponse = await fetch('http://localhost:8080/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    username: 'admin',
    password: '12345'
  })
});
const token = await loginResponse.text();

// 2. Obtener colaboradores
const colaboradoresResponse = await fetch('http://localhost:8080/api/colaboradores', {
  headers: {
    'Authorization': `Bearer ${token}`
  }
});
const colaboradores = await colaboradoresResponse.json();

// 3. Crear colaborador
const nuevoColaborador = await fetch('http://localhost:8080/api/colaboradores', {
  method: 'POST',
  headers: {
    'Authorization': `Bearer ${token}`,
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    nombre: "Nuevo",
    apellido: "Colaborador",
    dni: "12345678",
    telefono: "999888777",
    email: "nuevo@empresa.com",
    fechaIngreso: "2024-11-19",
    puesto: { id: 1 },
    sede: { id: 1 }
  })
});
```

---

## 📧 Contacto

Para dudas o problemas con la API, contactar al equipo de backend.
