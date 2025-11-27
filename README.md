JamTogether - Backend 

Este repositorio contiene el código fuente del servicio Backend para la plataforma JamTogether. Es una API RESTful construida con Java y Spring Boot que gestiona la lógica de negocio, la seguridad y la persistencia de datos para la conexión entre músicos y bandas.

Tecnologías Utilizadas

    Lenguaje: Java 17 / 21

    Framework Principal: Spring Boot 3.x

    Seguridad: Spring Security + JSON Web Tokens (JWT)

    Base de Datos: MySQL 

    ORM: Hibernate / Spring Data JPA

    Gestor de Dependencias: Maven

    Infraestructura: Desplegable en AWS EC2 (Ubuntu Linux)

Configuración e Instalación Local

Para ejecutar este proyecto en un entorno local:

1. Prerrequisitos

    Tener instalado Java JDK 17 o superior.

    Tener instalado Maven.

    Tener un servidor MySQL en ejecución.

2. Configuración de Base de Datos

Antes de iniciar la aplicación, se debe crear la base de datos en tu MySQL local.

3. Configuración de Credenciales

    Abrir el archivo src/main/resources/application.properties y asegurarse de que las credenciales coincidan con la instalación local de MySQL.

4. Ejecución

    Abrir una terminal en la carpeta raíz del proyecto y ejecutar: mvn spring-boot:run (La aplicación iniciará en el puerto 8080).

Seguridad y Autenticación

    El sistema utiliza una arquitectura basada en Tokens.

    Registro/Login: Son endpoints públicos. Al loguearse exitosamente, el servidor devuelve un Token JWT.

    Autorización: Para acceder a rutas protegidas (como crear una banda), el cliente debe enviar el token en la cabecera HTTP:

Protección de Recursos:

    El sistema verifica que el usuario sea el dueño del recurso antes de permitir ediciones (PUT).

    Las contraseñas se almacenan encriptadas usando BCrypt.

Documentación de Endpoints (API)

    POST---/api/auth/register---Registrar un nuevo usuario(Email/Password)---Público

    POST---/api/auth/login---Iniciar sesión y obtener Token---Público

Perfiles de Músicos

    GET---/api/profiles---Obtener lista de todos los músicos---Público
    GET---/api/profiles/{id}---Ver detalle de un músico específico---Público
    POST---/api/profiles---Crear perfil de músico---Privado
    PUT---/api/profiles/{id}---Editar perfil propio---Privado(Creador)

Bandas

    GET---/api/band---Obtener lista de todas las bandas---Público
    GET---/api/bands/{id}---Ver detalle de una banda específica---Público
    POST---/api/bands---Crear una nueva banda---Privado
    PUT---/api/bands/{id}---Editar banda propia---Privado(Creador)

Catálogos

    GET---/api/instruments---Lista de instrumentos disponibles---Público
    GET---/api/genres---Lista de géneros musicales disponibles---Público

Estructura del Proyecto

    El código sigue una arquitectura en capas estándar:

    controller: Maneja las peticiones HTTP y devuelve DTOs.

    service: Contiene la lógica de negocio y validaciones.

    repository: Interfaces JPA para la comunicación con la base de datos.

    model: Entidades JPA que representan las tablas de la BD.

    dto: Objetos de Transferencia de Datos para asegurar la información que entra y sale de la API.

    config: Configuración de Seguridad (CORS, CSRF, Filtros) y Beans.

    filter: Filtro JWT para interceptar y validar peticiones.

Datos Iniciales

    El proyecto incluye un CommandLineRunner que, al iniciarse por primera vez, precarga la base de datos con una lista estándar de Instrumentos y Géneros.