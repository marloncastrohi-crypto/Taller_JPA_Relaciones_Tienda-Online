# Tienda Online - Taller JPA Relaciones 


Incluye:
- Implementación completa de entidades y relaciones (OneToOne, OneToMany, ManyToMany, ManyToMany con entidad intermedia).
- DTOs y validaciones (jakarta validation).
- ControllerAdvice para manejo de errores y respuestas API.
- Servicios con reglas de negocio (validar stock, calcular totales, manejar estados).
- data.sql con datos de ejemplo.
- Colección Postman (`postman_collection.json`) con peticiones de ejemplo.
- Tests de integración que verifican decremento de stock, cálculo de totales y comportamiento ante items duplicados.
- H2 Console habilitada, SQL visible en logs.

Cómo ejecutar:
1. Java 17 y Maven.
2. `mvn test` para ejecutar tests.
3. `mvn spring-boot:run` para levantar la app.
4. H2 Console: http://localhost:8080/h2-console (jdbc:h2:mem:tienda, user: sa)

Nombre: 
Marlon Estiven Castro Hio