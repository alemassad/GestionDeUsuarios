# Api

Este proyecto es una API REST y frontend basico de manejo de usuarios desarrollada con las siguientes tecnologías:

## Backend
- **Java 24**
- **Spring Boot 3.5.5**
- **Spring Framework 6.x**
- **Spring Data JPA**
- **Hibernate**
- **MariaDB/MySQL**
- **JWT (JSON Web Token) con jjwt 0.11.5**
- **Argon2 para hash de contraseñas**
- **Maven**

## Frontend
- **HTML5**
- **CSS3**
- **JavaScript (ES6+)**
- **jQuery**
- **DataTables**
- **Bootstrap (vía vendor)**

## Seguridad
- Autenticación con JWT
- Hash de contraseñas con Argon2

## Estructura principal
- `src/main/java`: Código fuente Java
- `src/main/resources/static`: Archivos estáticos (HTML, CSS, JS, imágenes)
- `src/main/resources/application.properties`: Configuración de la aplicación

## Autor
- Desarrollado por [Tu Nombre]


## Cómo ejecutar
1. Copia el archivo de ejemplo:
	```
	cp src/main/resources/application.properties.example src/main/resources/application.properties
	```
	y completa tus datos de conexión y claves.
2. Ejecuta el proyecto con Maven o desde tu IDE.
3. Accede al frontend en `http://localhost:8080/`.

---

Si tienes dudas o necesitas ayuda, ¡abre un issue o contacta al autor!
