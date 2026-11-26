package org.example;

import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import modelo.Autor;
import modelo.Libro;
import modelo.ModeloBiblioteca;

import java.io.IOException;

public class MenuController {

    private static Stage stage;
    private static ModeloBiblioteca modelo = new ModeloBiblioteca();

    // TABLAS

    @FXML private TableView<Autor> tablaAutores;
    @FXML private TableColumn<Autor, Integer> colId;
    @FXML private TableColumn<Autor, String> colNombre;
    @FXML private TableColumn<Autor, String> colApellidos;
    @FXML private TableColumn<Autor, String> colNacionalidad;
    @FXML private TableColumn<Autor, String> colFechaNacimiento;
    @FXML private TextField campoBuscarAutor;

    @FXML private TableView<Libro> tablaLibros;
    @FXML private TableColumn<Libro, Integer> colIdLibro;
    @FXML private TableColumn<Libro, String> colTituloLibro;
    @FXML private TableColumn<Libro, String> colAutorLibro;
    @FXML private TableColumn<Libro, String> colUbicacionLibro;
    @FXML private TableColumn<Libro, Integer> colAnioLibro;
    @FXML private TableColumn<Libro, String> colEdicionLibro;
    @FXML private TableColumn<Libro, Integer> colPaginasLibro;
    @FXML private TextField campoBuscarLibro;

    // CAMPOS DE AUTORES

    @FXML private TextField campoIdAutor;
    @FXML private TextField campoNombreAutor;
    @FXML private TextField campoApellidosAutor;
    @FXML private TextField campoNacionalidad;
    @FXML private TextField campoFechaNacimiento;

    // CAMPOS DE LIBROS

    @FXML private TextField campoIdLibro;
    @FXML private TextField campoTitulo;
    @FXML private TextField campoAutorLibro;
    @FXML private TextField campoUbicacion;
    @FXML private TextField campoEdicion;
    @FXML private TextField campoNumeroPaginas;
    @FXML private TextField campoSinopsis;
    @FXML private TextField campoTipo;
    @FXML private TextField campoAnio;

    public static void setStage(Stage ventana) {
        stage = ventana;
    }

    // ABRIR PANTALLAS

    private void abrirPantalla(String archivo, String titulo) {
        try {
            Parent root = FXMLLoader.load(
                    MenuController.class.getResource("/" + archivo)
            );

            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // NAVEGACIÓN

    @FXML
    public void volverPrincipal() {
        abrirPantalla("principal.fxml", "Biblioteca - Menú Principal");
    }

    @FXML
    public void abrirLibros() {
        abrirPantalla("libros.fxml", "Gestión de Libros");
    }

    @FXML
    public void abrirAutores() {
        abrirPantalla("autores.fxml", "Gestión de Autores");
    }

    @FXML
    public void abrirSalir() {
        abrirPantalla("Salir.fxml", "Salir de la aplicación");
    }

    @FXML
    public void abrirAnadirLibro() {
        abrirPantalla("Anadir_libro.fxml", "Añadir Libro");
    }

    @FXML
    public void abrirModificarLibro() {
        abrirPantalla("Modificar_libro.fxml", "Modificar Libro");
    }

    @FXML
    public void abrirEliminarLibro() {
        abrirPantalla("Eliminar_libro.fxml", "Eliminar Libro");
    }

    @FXML
    public void volverLibros() {
        abrirPantalla("libros.fxml", "Gestión de Libros");
    }

    @FXML
    public void abrirAnadirAutor() {
        abrirPantalla("Anadir_autor.fxml", "Añadir Autor");
    }

    @FXML
    public void abrirModificarAutor() {
        abrirPantalla("Modificar_autor.fxml", "Modificar Autor");
    }

    @FXML
    public void abrirEliminarAutor() {
        abrirPantalla("Eliminar_autor.fxml", "Eliminar Autor");
    }

    @FXML
    public void volverAutores() {
        abrirPantalla("autores.fxml", "Gestión de Autores");
    }

    // INICIALIZAR TABLAS

    @FXML
    public void initialize() {

        if (tablaAutores != null) {
            colId.setCellValueFactory(new PropertyValueFactory<>("id"));
            colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            colApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
            colNacionalidad.setCellValueFactory(new PropertyValueFactory<>("nacionalidad"));
            colFechaNacimiento.setCellValueFactory(new PropertyValueFactory<>("fechaNacimiento"));

            FilteredList<Autor> lista = new FilteredList<>(
                    FXCollections.observableArrayList(modelo.obtenerAutores()),
                    autor -> true
            );

            tablaAutores.setItems(lista);

            campoBuscarAutor.textProperty().addListener((obs, anterior, nuevo) -> {
                lista.setPredicate(autor ->
                        nuevo == null || nuevo.isEmpty()
                                || autor.getNombre().toLowerCase().contains(nuevo.toLowerCase())
                                || autor.getApellidos().toLowerCase().contains(nuevo.toLowerCase())
                );
            });
        }

        if (tablaLibros != null) {
            colIdLibro.setCellValueFactory(new PropertyValueFactory<>("idLibro"));
            colTituloLibro.setCellValueFactory(new PropertyValueFactory<>("titulo"));
            colAutorLibro.setCellValueFactory(new PropertyValueFactory<>("autor"));
            colUbicacionLibro.setCellValueFactory(new PropertyValueFactory<>("ubicacion"));
            colAnioLibro.setCellValueFactory(new PropertyValueFactory<>("anio"));
            colEdicionLibro.setCellValueFactory(new PropertyValueFactory<>("edicion"));
            colPaginasLibro.setCellValueFactory(new PropertyValueFactory<>("numeroPaginas"));

            FilteredList<Libro> lista = new FilteredList<>(
                    FXCollections.observableArrayList(modelo.obtenerLibros()),
                    libro -> true
            );

            tablaLibros.setItems(lista);

            campoBuscarLibro.textProperty().addListener((obs, anterior, nuevo) -> {
                lista.setPredicate(libro ->
                        nuevo == null || nuevo.isEmpty()
                                || libro.getTitulo().toLowerCase().contains(nuevo.toLowerCase())
                                || String.valueOf(libro.getIdLibro()).contains(nuevo)
                );
            });
        }
    }

    // AÑADIR AUTOR

    @FXML
    public void guardarAutor() {
        try {
            int id = Integer.parseInt(campoIdAutor.getText());

            if (campoNombreAutor.getText().isEmpty()
                    || campoApellidosAutor.getText().isEmpty()
                    || campoNacionalidad.getText().isEmpty()
                    || campoFechaNacimiento.getText().isEmpty()) {
                mostrarMensaje("Debes rellenar todos los campos.");
                return;
            }

            if (modelo.buscarAutor(id) != null) {
                mostrarMensaje("Ya existe un autor con ese ID.");
                return;
            }

            Autor autor = new Autor(
                    id,
                    campoNombreAutor.getText(),
                    campoApellidosAutor.getText(),
                    campoNacionalidad.getText(),
                    campoFechaNacimiento.getText()
            );

            modelo.anadirAutor(autor);
            mostrarMensaje("Autor guardado correctamente.");
            volverAutores();

        } catch (NumberFormatException e) {
            mostrarMensaje("El ID debe ser un número.");
        }
    }

    // AÑADIR LIBRO

    @FXML
    public void guardarLibro() {
        try {
            if (campoIdLibro.getText().isEmpty()
                    || campoTitulo.getText().isEmpty()
                    || campoAutorLibro.getText().isEmpty()
                    || campoUbicacion.getText().isEmpty()
                    || campoEdicion.getText().isEmpty()
                    || campoNumeroPaginas.getText().isEmpty()
                    || campoSinopsis.getText().isEmpty()
                    || campoTipo.getText().isEmpty()
                    || campoAnio.getText().isEmpty()) {
                mostrarMensaje("Debes rellenar todos los campos.");
                return;
            }

            int id = Integer.parseInt(campoIdLibro.getText());
            int paginas = Integer.parseInt(campoNumeroPaginas.getText());
            int anio = Integer.parseInt(campoAnio.getText());

            if (modelo.buscarLibro(id) != null) {
                mostrarMensaje("Ya existe un libro con ese ID.");
                return;
            }

            Libro libro = new Libro(
                    id,
                    campoTitulo.getText(),
                    campoAutorLibro.getText(),
                    campoUbicacion.getText(),
                    campoEdicion.getText(),
                    paginas,
                    campoSinopsis.getText(),
                    campoTipo.getText(),
                    anio
            );

            modelo.anadirLibro(libro);
            mostrarMensaje("Libro guardado correctamente.");
            volverLibros();

        } catch (NumberFormatException e) {
            mostrarMensaje("El ID, las páginas y el año deben ser números.");
        }
    }

    // MODIFICAR AUTOR

    @FXML
    public void modificarAutor() {
        try {
            int id = Integer.parseInt(campoIdAutor.getText());

            if (modelo.buscarAutor(id) == null) {
                mostrarMensaje("No existe ningún autor con ese ID.");
                return;
            }

            if (campoNombreAutor.getText().isEmpty()
                    || campoApellidosAutor.getText().isEmpty()
                    || campoNacionalidad.getText().isEmpty()
                    || campoFechaNacimiento.getText().isEmpty()) {
                mostrarMensaje("Debes rellenar todos los campos.");
                return;
            }

            modelo.modificarAutor(
                    id,
                    campoNombreAutor.getText(),
                    campoApellidosAutor.getText(),
                    campoNacionalidad.getText(),
                    campoFechaNacimiento.getText()
            );

            mostrarMensaje("Autor modificado correctamente.");
            volverAutores();

        } catch (NumberFormatException e) {
            mostrarMensaje("El ID debe ser un número.");
        }
    }

    // MODIFICAR LIBRO

    @FXML
    public void modificarLibro() {
        try {
            int id = Integer.parseInt(campoIdLibro.getText());

            if (modelo.buscarLibro(id) == null) {
                mostrarMensaje("No existe ningún libro con ese ID.");
                return;
            }

            if (campoTitulo.getText().isEmpty()
                    || campoAutorLibro.getText().isEmpty()
                    || campoUbicacion.getText().isEmpty()
                    || campoEdicion.getText().isEmpty()
                    || campoNumeroPaginas.getText().isEmpty()
                    || campoSinopsis.getText().isEmpty()
                    || campoTipo.getText().isEmpty()
                    || campoAnio.getText().isEmpty()) {
                mostrarMensaje("Debes rellenar todos los campos.");
                return;
            }

            int paginas = Integer.parseInt(campoNumeroPaginas.getText());
            int anio = Integer.parseInt(campoAnio.getText());

            modelo.modificarLibro(
                    id,
                    campoTitulo.getText(),
                    campoAutorLibro.getText(),
                    campoUbicacion.getText(),
                    campoEdicion.getText(),
                    paginas,
                    campoSinopsis.getText(),
                    campoTipo.getText(),
                    anio
            );

            mostrarMensaje("Libro modificado correctamente.");
            volverLibros();

        } catch (NumberFormatException e) {
            mostrarMensaje("El ID, las páginas y el año deben ser números.");
        }
    }

    // ELIMINAR AUTOR

    @FXML
    public void eliminarAutor() {
        try {
            int id = Integer.parseInt(campoIdAutor.getText());

            if (modelo.buscarAutor(id) == null) {
                mostrarMensaje("No existe ningún autor con ese ID.");
                return;
            }

            modelo.eliminarAutor(id);
            mostrarMensaje("Autor eliminado correctamente.");
            volverAutores();

        } catch (NumberFormatException e) {
            mostrarMensaje("Introduce un ID válido.");
        }
    }

    // ELIMINAR LIBRO

    @FXML
    public void eliminarLibro() {
        try {
            int id = Integer.parseInt(campoIdLibro.getText());

            if (modelo.buscarLibro(id) == null) {
                mostrarMensaje("No existe ningún libro con ese ID.");
                return;
            }

            modelo.eliminarLibro(id);
            mostrarMensaje("Libro eliminado correctamente.");
            volverLibros();

        } catch (NumberFormatException e) {
            mostrarMensaje("Introduce un ID válido.");
        }
    }

    // MENSAJES

    private void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Gestión de biblioteca");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    // SALIR

    @FXML
    public void confirmarSalir() {
        if (stage != null) {
            stage.close();
        }
    }

    @FXML
    public void cancelarSalir() {
        volverPrincipal();
    }
}