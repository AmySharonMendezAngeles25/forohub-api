
```md
# ForoHub API

API REST desarrollada con Spring Boot para la gestión de tópicos de un foro. 
El sistema permite autenticación mediante JWT y operaciones CRUD sobre los tópicos.

## TECNOLOGIAS UTILIZADAS 

- Java 21
- Spring Boot
- Spring Security
- JWT
- PostgreSQL
- Maven

*FUNCIONALIDADES*

- Autenticación con JWT
- Creación de tópicos
- Listado de tópicos
- Actualización de tópicos
- Eliminación de tópicos
- Control de acceso con token

## CONFIGURACION DEL PROYECTO 

1. Clonar el repositorio
2. Abrir el proyecto en IntelliJ
3. Configurar la base de datos PostgreSQL
4. Ejecutar la aplicación

## ENDPOINTS PRINCIPALES

### Login

POST /login

EJEMPLO DE SOLICITUD:

```json
{
 "login": "usuario",
 "password": "123456"
}

RESPUESTA

Token JWT para autenticación.

##TOPICOS 
GET /topicos
POST /topicos
PUT /topicos/{id}
DELETE /topicos/{id}

todas las solicitudes requieren:
Authorization: Bearer TOKEN 

AUTOR 
Proyecto desarrollado como parte del challenge de backend.

---

# 5️⃣ Cómo se verá

Cuando lo subas a **:contentReference[oaicite:2]{index=2}**, se verá como una **página bonita con títulos, listas y código**.

---

# 6️⃣ Cómo subirlo a GitHub

En la terminal del proyecto:

git add README.md
git commit -m "Agrega README del proyecto"
git push 