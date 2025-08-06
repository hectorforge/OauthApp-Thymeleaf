# OauthApp - Proyecto Spring Boot con Google OAuth2 y MySQL

Este proyecto es una aplicación Spring Boot que utiliza autenticación OAuth2 con Google y almacena los datos de los usuarios en una base de datos MySQL.

## Requisitos

- Java 17+
- Maven 3.8+
- MySQL 8+
- Una cuenta de Google Developer Console

## Configuración del proyecto

### 1. Base de Datos MySQL

Debes tener una base de datos MySQL creada con el siguiente nombre "users_db"

### 2. Variables de entorno usadas
DB_USER=myuser
DB_PASS=mypassword
API_GOOGLE_ID=tu-client-id-de-google
API_GOOGLE_SECRET=tu-client-secret-de-google

### 3. ¿Cómo obtener el API_GOOGLE_ID y API_GOOGLE_SECRET?
Para habilitar la autenticación con Google en tu aplicación, necesitas obtener las credenciales OAuth2 desde la consola de Google Cloud. Aquí están los pasos:

Paso a paso para generar tus credenciales de Google OAuth2:
Ve a la Google Cloud Console.
Inicia sesión con tu cuenta de Google.
Crea un nuevo proyecto o selecciona uno existente.
En el menú de navegación, ve a APIs y servicios > Pantalla de consentimiento OAuth:
Elige "Externo".
Completa la información básica (nombre de la aplicación, correo, etc.).

En "Ámbitos", puedes dejar los predeterminados o agregar más si los necesitas.
En "Usuarios de prueba", añade tu correo o los correos que podrán usar el login mientras la app esté en modo de prueba.
Ahora ve a APIs y servicios > Credenciales:
Haz clic en Crear credenciales > ID de cliente de OAuth.
Tipo de aplicación: selecciona Aplicación web.
Nombre: elige uno descriptivo (por ejemplo, OauthApp Web Client).
En URIs de redireccionamiento autorizados, añade la URL de redirección que usa tu app Spring Boot:
http://localhost:8080/login/oauth2/code/google

Haz clic en Crear. Google te mostrará el:
ID de cliente → este es el valor para API_GOOGLE_ID
Secreto de cliente → este es el valor para API_GOOGLE_SECRET
