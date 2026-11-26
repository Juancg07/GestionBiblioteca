# Gestión de Biblioteca

Aplicación de escritorio desarrollada con **Java y JavaFX** para gestionar la información de una biblioteca mediante una interfaz gráfica sencilla e intuitiva.

El proyecto permite administrar libros y autores, facilitando las operaciones habituales de gestión y organización de una biblioteca.

## Funcionalidades

###  Gestión de libros
- Añadir nuevos libros.
- Consultar los libros registrados.
- Modificar la información de los libros.
- Eliminar libros.
- Buscar libros por título o identificador.

###  Gestión de autores
- Añadir nuevos autores.
- Consultar los autores registrados.
- Modificar los datos de los autores.
- Eliminar autores.

###  Interfaz gráfica
- Menú principal para acceder a las diferentes secciones.
- Ventanas independientes para cada operación.
- Navegación entre las distintas pantallas de la aplicación.

##  Tecnologías utilizadas

| Java | Lenguaje de programación |
| JavaFX | Desarrollo de la interfaz gráfica |
| FXML | Diseño de las ventanas |
| Maven | Gestión del proyecto y dependencias |
| IntelliJ IDEA | Entorno de desarrollo |
| Git y GitHub | Control de versiones |

## 📂 Estructura del proyecto

GestionBiblioteca/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── modelo/
│       │   │   ├── Autor.java
│       │   │   ├── Libro.java
│       │   │   └── ModeloBiblioteca.java
│       │   │
│       │   └── org/example/
│       │       ├── Main.java
│       │       └── MenuController.java
│       │
│       └── resources/
│           ├── principal.fxml
│           ├── libros.fxml
│           ├── autores.fxml
│           ├── Anadir_libro.fxml
│           ├── Modificar_libro.fxml
│           ├── Eliminar_libro.fxml
│           ├── Anadir_autor.fxml
│           ├── Modificar_autor.fxml
│           ├── Eliminar_autor.fxml
│           └── Salir.fxml
│
├── pom.xml
└── README.md


##  Objetivo del proyecto

Poner en práctica los conocimientos de programación en Java, desarrollo de interfaces gráficas con JavaFX, organización del código y separación entre el modelo y la interfaz de usuario.

##  Autor

**Juan Cerrato**

- GitHub: [@Juancg07](https://github.com/Juancg07)
- Repositorio: [GestionBiblioteca](https://github.com/Juancg07/GestionBiblioteca)
