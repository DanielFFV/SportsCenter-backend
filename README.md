# 🏃 SportsCenter Backend

<div align="center">

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

**Backend RESTful para la gestión y registro de corredores en carreras deportivas.**  
Arquitectura modular, escalable y lista para producción con Spring Boot y PostgreSQL.

[📖 Documentación](#-instalación-y-ejecución) · [🐛 Reportar Bug](https://github.com/DanielFFV/SportsCenter-backend/issues) · [✨ Solicitar Feature](https://github.com/DanielFFV/SportsCenter-backend/issues)

</div>

---

## 📋 Tabla de contenidos

- [Descripción general](#-descripción-general)
- [Características principales](#-características-principales)
- [Tecnologías utilizadas](#️-tecnologías-utilizadas)
- [Requisitos previos](#-requisitos-previos)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Instalación y ejecución](#-instalación-y-ejecución)
- [Variables de entorno](#-variables-de-entorno)
- [Endpoints de la API](#-endpoints-de-la-api)
- [Colección Postman](#-colección-postman)
- [Contribuciones](#-contribuciones)
- [Licencia](#-licencia)
- [Contacto](#-contacto)

---

## 📌 Descripción general

**SportsCenter Backend** es una API RESTful construida con Spring Boot que permite a organizadores y participantes gestionar de forma eficiente todo el ciclo de vida de una carrera deportiva: desde el registro de corredores hasta la publicación de resultados finales.

El proyecto sigue principios de arquitectura en capas (Controller → Service → Repository) para garantizar un código mantenible, testeable y extensible.

---

## 🚀 Características principales

| Funcionalidad | Descripción |
|---|---|
| 👤 **Registro de corredores** | Creación, actualización y administración de perfiles de participantes |
| 📋 **Gestión de inscripciones** | Asociación de corredores a eventos deportivos con control de cupos |
| 🏅 **Resultados y estadísticas** | Almacenamiento y consulta de tiempos, posiciones y clasificaciones |
| 🧩 **Arquitectura modular** | Separación clara de capas: controladores, servicios y repositorios |
| 🔗 **API RESTful** | Endpoints documentados y compatibles con cualquier cliente HTTP |
| 🧪 **Pruebas con Postman** | Colección lista para importar y probar todos los endpoints |

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Versión | Uso |
|---|---|---|
| **Java** | 17+ | Lenguaje principal |
| **Spring Boot** | 3.x | Framework web y de aplicación |
| **Spring Data JPA** | — | Capa de persistencia |
| **Spring Web** | — | Exposición de endpoints REST |
| **Maven** | 3.8+ | Gestión de dependencias y build |
| **PostgreSQL** | 14+ | Base de datos relacional |
| **Postman** | — | Pruebas y documentación de API |

---

## ✅ Requisitos previos

Antes de comenzar, asegúrate de tener instalado:

- **Java JDK 17+** → [Descargar](https://adoptium.net/)
- **Maven 3.8+** → [Descargar](https://maven.apache.org/download.cgi)
- **PostgreSQL 14+** → [Descargar](https://www.postgresql.org/download/)
- **Postman** *(opcional, para pruebas)* → [Descargar](https://www.postman.com/downloads/)

---

## 📂 Estructura del proyecto

```
SportsCenter-backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/inscripciones/demo/
│   │   │       ├── controller/          # Controladores REST (endpoints de la API)
│   │   │       ├── domain/              # Entidades y objetos del dominio de negocio
│   │   │       ├── repository/          # Interfaces de persistencia con PostgreSQL (JPA)
│   │   │       ├── usecase/             # Lógica de aplicación (casos de uso)
│   │   │       ├── DemoApplication.java # Punto de entrada de Spring Boot
│   │   │       └── WebConfig.java       # Configuración adicional (CORS, beans, etc.)
│   │   └── resources/
│   │       ├── application.yml          # Configuración principal
│   │       └── application-dev.yml      # Configuración para entorno de desarrollo
│   └── test/
│       └── java/com/inscripciones/demo/ # Pruebas unitarias e integración
├── target/                              # Archivos compilados (generado por Maven)
├── Demo.postman_collection.json         # Colección de pruebas de API
├── pom.xml                              # Configuración de dependencias Maven
├── mvnw / mvnw.cmd                      # Maven Wrapper (no requiere Maven instalado)
├── .gitignore
└── README.md
```

---

## ⚙️ Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/DanielFFV/SportsCenter-backend.git
cd SportsCenter-backend
```

### 2. Crear la base de datos en PostgreSQL

Conéctate a tu instancia de PostgreSQL y ejecuta:

```sql
CREATE DATABASE sportscenter;
```

### 3. Configurar las variables de entorno

Crea un archivo `.env` en la raíz del proyecto o configura directamente `src/main/resources/application.properties`:

```properties
# Conexión a la base de datos
spring.datasource.url=jdbc:postgresql://localhost:5432/sportscenter
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña

# Hibernate / JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Puerto del servidor (opcional, por defecto 8080)
server.port=8080
```

> ⚠️ **Importante:** No subas credenciales reales al repositorio. Usa variables de entorno o un archivo `.env` excluido en `.gitignore`.

### 4. Compilar el proyecto

```bash
mvn clean install
```

### 5. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080`

---

## 🔐 Variables de entorno

| Variable | Descripción | Valor por defecto |
|---|---|---|
| `DB_URL` | URL de conexión a PostgreSQL | `jdbc:postgresql://localhost:5432/sportscenter` |
| `DB_USERNAME` | Usuario de PostgreSQL | — |
| `DB_PASSWORD` | Contraseña de PostgreSQL | — |
| `SERVER_PORT` | Puerto de la aplicación | `8080` |

---

## 🔌 Endpoints de la API

> Base URL: `http://localhost:8080/api`

### 👤 Corredores (`/runners`)

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/runners` | Lista todos los corredores |
| `GET` | `/runners/{id}` | Obtiene un corredor por ID |
| `POST` | `/runners` | Registra un nuevo corredor |
| `PUT` | `/runners/{id}` | Actualiza los datos de un corredor |
| `DELETE` | `/runners/{id}` | Elimina un corredor |

### 📋 Inscripciones (`/registrations`)

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/registrations` | Lista todas las inscripciones |
| `POST` | `/registrations` | Inscribe un corredor en un evento |
| `DELETE` | `/registrations/{id}` | Cancela una inscripción |

### 🏅 Resultados (`/results`)

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/results` | Consulta todos los resultados |
| `GET` | `/results/event/{eventId}` | Resultados por evento |
| `POST` | `/results` | Registra el resultado de un corredor |

---

## 🧪 Colección Postman

El archivo `Demo.postman_collection.json` incluye todos los endpoints preconfigurados.

**Pasos para importar:**

1. Abre Postman.
2. Haz clic en **Import** → selecciona el archivo `Demo.postman_collection.json`.
3. Configura la variable de entorno `base_url` con `http://localhost:8080`.
4. ¡Listo! Prueba cualquier endpoint directamente.

---

## 🤝 Contribuciones

¡Las contribuciones son bienvenidas! Por favor sigue estos pasos:

1. Haz un **fork** del repositorio.
2. Crea una rama para tu funcionalidad:
   ```bash
   git checkout -b feature/nueva-funcionalidad
   ```
3. Realiza tus cambios y haz commit:
   ```bash
   git commit -m "feat: agrega nueva funcionalidad"
   ```
4. Sube tu rama:
   ```bash
   git push origin feature/nueva-funcionalidad
   ```
5. Abre un **Pull Request** describiendo tus cambios.

> 💡 Para cambios importantes, abre primero un [Issue](https://github.com/DanielFFV/SportsCenter-backend/issues) para discutirlo.

---

## 📜 Licencia

Este proyecto está bajo la **Licencia MIT**. Consulta el archivo [LICENSE](./LICENSE) para más detalles.

---

## 📬 Contacto

**Daniel FFV** — [@DanielFFV](https://github.com/DanielFFV)

🔗 Proyecto: [https://github.com/DanielFFV/SportsCenter-backend](https://github.com/DanielFFV/SportsCenter-backend)

---

<div align="center">
  <sub>Hecho con ☕ y Spring Boot</sub>
</div>
