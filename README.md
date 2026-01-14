# LiterAlura - Challenge Alura Latam

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)

## 📖 Descripción del Proyecto
**LiterAlura** es un catálogo de libros interactivo que consume datos de la API [Gutendex](https://gutendex.com/). El sistema permite realizar búsquedas de libros, persistir la información en una base de datos relacional y realizar consultas avanzadas sobre los libros y autores registrados.

Este proyecto fue desarrollado como parte del Challenge de la formación Java Orientado a Objetos de **Alura Latam**.

---

## 🚀 Funcionalidades
El sistema ofrece un menú interactivo por consola con las siguientes opciones:

1.  **Buscar libro por título:** Obtiene datos desde la API externa y los guarda automáticamente en la base de datos (evitando duplicados mediante restricciones de SQL).
2.  **Listar libros registrados:** Muestra todos los libros almacenados en la base de datos PostgreSQL.
3.  **Listar autores registrados:** Muestra la lista de autores con sus años de nacimiento y fallecimiento.
4.  **Listar autores vivos en un año determinado:** Filtra autores que se encontraban con vida en el año ingresado por el usuario.
5.  **Listar libros por idioma:** Permite buscar libros filtrando por siglas de idioma (ej: `es` para español, `en` para inglés) y muestra la cantidad total encontrada.

---

## 🛠️ Tecnologías Utilizadas
* **Java 17**
* **Spring Boot 3+**
* **Spring Data JPA**
* **PostgreSQL** (Base de datos relacional)
* **Jackson** (Para el mapeo de JSON a Objetos/Records)
* **Gutendex API** (Fuente de datos externa)

---

## 📊 Estructura de la Base de Datos
El proyecto utiliza una relación de **Uno a Muchos** (`@OneToMany` / `@ManyToOne`) entre las entidades `Autor` y `Libro`:
* Un **Autor** puede tener muchos libros registrados.
* Un **Libro** pertenece a un único autor.

---

## 📋 Requisitos Previos
* JDK 17 o superior.
* Maven 3.6+.
* PostgreSQL instalado y configurado.
* Variables de Entorno configuradas para la conexión a la DB:
    * `DB_HOST`: URL de tu base de datos.
    * `DB_NAME`: Nombre de la base de datos.
    * `DB_USER`: Tu usuario de Postgres.
    * `DB_PASSWORD`: Tu contraseña de Postgres.

---

## ⚙️ Cómo ejecutar el proyecto
1.  Clona el repositorio:
    ```bash
    git clone [https://github.com/CarlosS13/challengeLiteralura.git](https://github.com/CarlosS13/challengeLiteralura.git)
    ```
2.  Configura tus variables de entorno en tu IDE (IntelliJ IDEA recomendado).
3.  Ejecuta la aplicación desde la clase `LiteraluraApplication`.

---

## 👨‍💻 Autor
Desarrollado por **CarlosS13** como parte del programa Alura Latam - G6.