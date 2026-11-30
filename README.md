# Catálogo de productos con Spring Boot

Proyecto de Acceso a Datos para practicar el catálogo de los apuntes. Usa **Java 25**, **Spring Boot 4.2.0** y **Maven Wrapper 3.3.4**, que descarga y ejecuta **Maven 3.10.2**. El `pom.xml` de la raíz abre los dos módulos en el IDE.

## Arrancar el catálogo

Con el JDK 25 instalado, desde la raíz del proyecto:

```sh
./mvnw -version
./mvnw -pl catalogo spring-boot:run -Dspring-boot.run.profiles=dev
```

En Windows se usa `.\mvnw.cmd` en los mismos comandos. Maven Wrapper descarga Maven en la primera ejecución si no está disponible. H2 se ejecuta en memoria y el perfil `dev` carga tres productos de ejemplo. Al detener la aplicación, se pierde el contenido de H2.

| URL local | Qué se puede probar |
| --- | --- |
| [Catálogo](http://localhost:8080/productos) | Listado y búsqueda por nombre |
| [Nuevo producto](http://localhost:8080/productos/nuevo) | Formulario Thymeleaf con validación |
| [API de productos](http://localhost:8080/api/productos) | Listado JSON y filtro `?nombre=cuaderno`. `GET /api/productos/{id}` consulta uno |
| [Swagger UI](http://localhost:8080/swagger-ui/index.html) | Probar el POST desde el navegador |
| [GraphiQL](http://localhost:8080/graphiql) | Consultar los campos elegidos mediante GraphQL |
| [Estado](http://localhost:8080/actuator/health) | Comprobar si la aplicación y la base de datos responden |

Ejemplo de alta. Una petición válida devuelve `201 Created` y la cabecera `Location`. Un nombre vacío devuelve `400 Bad Request` con los errores de campo.

```sh
curl -i http://localhost:8080/api/productos \
  -H 'Content-Type: application/json' \
  -d '{"nombre":"Lápiz de grafito","marca":"Trazo Sur"}'
```

En GraphiQL se puede ejecutar `{ productos(nombre: "cuaderno") { id nombre marca } }`.

## Ubicar los ejemplos

| Parte de los apuntes | Dónde está en el proyecto |
| --- | --- |
| Capas, beans, constructores, DTO, mapeo y excepciones | `catalogo/src/main/java/es/iesteis/catalogo/`. Las clases `DemoCatalogo`, `DemoCatalogoSpring` y `DemoCatalogoConBean` se ejecutan desde el IDE. Comparan el ensamblado con Java, el escaneo de Spring y el registro con `@Bean`. |
| Catálogo web, API REST y persistencia | `catalogo/src/main/java/es/iesteis/inventario/`. El formulario de los apuntes se adapta al alta de productos y comparte el DTO de entrada con la API. |
| Relaciones e herencia con JPA | En `model`, `Fabricante`, `ProductoRelacionado` y `Categoria` muestran las relaciones. `MaterialCatalogo`, `ProductoFisico` y `ProductoDigital` muestran `SINGLE_TABLE`. `ModelosJpaTest` comprueba ambas prácticas con datos reales. |
| Strategy, segregación de interfaces y JUnit | Paquetes `es.iesteis.catalogo.entrega` y `es.iesteis.catalogo.solid`, y `ServicioEntregaTest`. |
| MongoDB | Módulo `mongodb`. El ejemplo puede ejecutarse por separado del catálogo SQL. |

Para comparar `JOINED` y `TABLE_PER_CLASS`, se cambian las anotaciones de la jerarquía según el capítulo 023 y se ejecuta la misma prueba contra una H2 nueva. Durante ese experimento, Hibernate genera el esquema para la estrategia elegida.

```sh
./mvnw -pl catalogo test -Dtest=ModelosJpaTest \
  -Dspring.flyway.enabled=false -Dspring.jpa.hibernate.ddl-auto=create-drop
```

## Ejecutar las pruebas

```sh
./mvnw verify
npm ci
npx playwright install chromium
npm run test:e2e
```

Maven ejecuta pruebas unitarias, del controlador MVC, de integración JPA y del perfil de seguridad. Playwright inicia el JAR empaquetado en el puerto local 18080 y verifica el alta y la validación del formulario, el alta REST, la consulta GraphQL y el documento OpenAPI.

La aplicación incorpora CSS propio. Para probar Tailwind en el formulario, se genera la hoja antes de arrancar la aplicación con la propiedad correspondiente.

```sh
npm ci
npm run css
./mvnw -pl catalogo spring-boot:run '-Dspring-boot.run.arguments=--catalogo.tailwind=true'
```

## Probar MongoDB

```sh
docker compose --profile nosql up -d mongo
./mvnw -pl mongodb package
java -jar mongodb/target/mongodb-1.0.0.jar ejemplo
java -jar mongodb/target/mongodb-1.0.0.jar crear "Libreta A6" "Papel Norte" papeleria
java -jar mongodb/target/mongodb-1.0.0.jar listar papeleria
```

`ejemplo` guarda una muestra con ID fijo para poder repetir el comando. `crear` pide al repositorio que genere el ID. `listar` consulta por etiqueta. `MONGODB_URI` cambia la conexión. El archivo [consultas.js](mongodb/ejercicios/consultas.js) ejecuta las consultas y el análisis del índice del capítulo 042 sobre una colección de prácticas.

```sh
docker compose exec -T mongo mongosh --quiet < mongodb/ejercicios/consultas.js
```

## Docker y PostgreSQL

Con Docker Compose se puede arrancar el catálogo con H2. La compilación de la imagen ejecuta el Maven Wrapper y el contenedor expone la aplicación en el puerto 8080.

```sh
docker compose up --build catalogo
```

Para conservar los datos, se inicia PostgreSQL y se arranca el JAR con el perfil `prod`. Flyway crea el esquema al inicio y Hibernate lo valida. `aula-local` es la contraseña de la instancia local de prácticas de Compose.

```sh
docker compose --profile sql up -d postgres
./mvnw -pl catalogo package
DB_URL=jdbc:postgresql://localhost:5432/inventario DB_USER=catalogo DB_PASSWORD=aula-local \
  java -jar catalogo/target/catalogo-1.0.0.jar --spring.profiles.active=prod
```

El perfil `seguridad` permite consultar el catálogo y exige el rol `EDITOR` para crear productos. Para probarlo en el navegador, se define `CATALOGO_EDITOR_PASSWORD`, se activa ese perfil y se inicia sesión como `editor` en `/login`. El formulario de alta conserva la protección CSRF. Para publicar el ejemplo en un servidor, se activan los perfiles `prod,seguridad` y se suministran las credenciales de la base de datos y del editor mediante variables de entorno. La comprobación de salud se encuentra en `/actuator/health`.
