# Sistema Aerolínea

Sistema de gestión de aerolínea.
infraestructura de una aerolínea mediante una API REST consumida por un frontend

---

## Tecnologías utilizadas

| Componente | Tecnología |
|---|---|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.5.14 |
| ORM | Hibernate / Spring Data JPA |
| Base de datos | MySQL (XAMPP/MariaDB) |
| Mapeo DTO | ModelMapper 3.2.0 |
| Reducción boilerplate | Lombok |
| Validaciones | Jakarta Validation (`spring-boot-starter-validation`) |
| Frontend | React + Bootstrap 5.3.3 |
| Build | Gradle |
| IDE | IntelliJ IDEA |
| Documentación | JavaDoc |

---

## Arquitectura del proyecto

```
Browser (React)
        ↕ HTTP JSON (fetch)
@RestController  ←→  @Service  ←→  JpaRepository  ←→  MySQL
        ↕
      DTOs
```

### Estructura de paquetes

```
com.aerolinea.SistemaAerolinea
├── config/         
├── controller/     
├── dto/            
├── entities/        
├── repositories/     
├── services/        
└── SistemaVuelosApplication.java

src/main/resources/
├── static/
│   ├── React
└── application.properties
```

---

## Configuración y ejecución

### Requisitos previos
- Java 17
- XAMPP con MySQL corriendo
- IntelliJ IDEA

### Configuración de la base de datos
El archivo `application.properties` ya está configurado para conectarse a MySQL local:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sistemavuelos?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=280503
spring.jpa.hibernate.ddl-auto=update
server.port=5173
```

> Si tu contraseña de MySQL es distinta, modificá `spring.datasource.password` antes de ejecutar.

### Ejecución
1. Iniciar XAMPP y activar el módulo MySQL
2. Ejecutar la aplicación desde IntelliJ o con `.\mvnw spring-boot:run`
3. Instalar Dependecias de React `npm install`
4. Ejecutar Frontend de React con `npm run dev`
5. Abrir el navegador en `http://localhost:5173`

La base de datos se crea automáticamente. Al iniciar por primera vez, el `DataLoader`
carga datos de prueba automáticamente.

## Documentación JavaDoc

La documentación JavaDoc se generaria automáticamente con cada push a `main`
mediante GitHub Actions y se publica en GitHub Pages. Pero tuve un problema con GitHub Action
ya que me daba un error a la hora de correr el javadoc.yml por que mi cuenta estaba bloqueada
por temas de billing issue. Me decia "The job was not started because your account is locked due to a billing issue"
por ende no pude realizar correctamente la dicumentacion.

---
