# Pet System (Spring Boot 3.5.6, WebFlux + R2DBC MySQL, API Gateway)

## Requisitos
- Java 21
- Maven 3.9+
- XAMPP (MySQL activo, puerto 3306)
- IntelliJ IDEA (Ultimate recomendado)

## Pasos
1. **Base de datos**: abre *phpMyAdmin* o la consola de MySQL y ejecuta `scripts/mysql_init.sql`.
2. **Importar proyecto**: en IntelliJ → *Open* → selecciona la carpeta `pet-system` (raíz con el `pom.xml` padre) → *Open as Project*.
3. En el panel *Maven* haz **Reload All Maven Projects**.
4. Arranca servicios en este orden (cada uno con su `main`):
   - `mascotas-service` → `MascotasServiceApplication`
   - `citas-service` → `CitasServiceApplication`
   - `api-gateway` → `ApiGatewayApplication`
5. **Probar**: usa Postman e importa la colección `postman/pet-system.postman_collection.json` y el entorno `postman/pet-system.postman_environment.json`. Asegúrate de que `base_url` apunta a `http://localhost:8080`.

## Puertos
- mascotas-service: `8081`
- citas-service: `8082`
- api-gateway: `8080`

## Notas
- Cambia usuario/clave de MySQL en `application.yml` de cada servicio si tu MySQL tiene contraseña.
- Endpoints expuestos bajo el gateway: `/api/mascotas/**` y `/api/citas/**`.
