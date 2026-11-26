package modelo;

import java.util.ArrayList;

public class ModeloBiblioteca {

    private ArrayList<Libro> libros;
    private ArrayList<Autor> autores;

    public ModeloBiblioteca() {
        libros = new ArrayList<>();
        autores = new ArrayList<>();
    }

    // MÉTODOS DE AUTORES

    public void anadirAutor(Autor autor) {
        if (buscarAutor(autor.getId()) == null) {
            autores.add(autor);
        }
    }

    public ArrayList<Autor> obtenerAutores() {
        return autores;
    }

    public Autor buscarAutor(int id) {
        for (Autor autor : autores) {
            if (autor.getId() == id) {
                return autor;
            }
        }
        return null;
    }

    public void modificarAutor(int id, String nombre, String apellidos,
                               String nacionalidad, String fechaNacimiento) {

        Autor autor = buscarAutor(id);

        if (autor != null) {
            autor.setNombre(nombre);
            autor.setApellidos(apellidos);
            autor.setNacionalidad(nacionalidad);
            autor.setFechaNacimiento(fechaNacimiento);
        }
    }

    public void eliminarAutor(int id) {
        Autor autor = buscarAutor(id);

        if (autor != null) {
            autores.remove(autor);
        }
    }

    // MÉTODOS DE LIBROS

    public void anadirLibro(Libro libro) {
        if (buscarLibro(libro.getIdLibro()) == null) {
            libros.add(libro);
        }
    }

    public ArrayList<Libro> obtenerLibros() {
        return libros;
    }

    public Libro buscarLibro(int idLibro) {
        for (Libro libro : libros) {
            if (libro.getIdLibro() == idLibro) {
                return libro;
            }
        }
        return null;
    }

    public void modificarLibro(int idLibro, String titulo, String autor,
                               String ubicacion, String edicion,
                               int numeroPaginas, String sinopsis,
                               String tipo, int anio) {

        Libro libro = buscarLibro(idLibro);

        if (libro != null) {
            libro.setTitulo(titulo);
            libro.setAutor(autor);
            libro.setUbicacion(ubicacion);
            libro.setEdicion(edicion);
            libro.setNumeroPaginas(numeroPaginas);
            libro.setSinopsis(sinopsis);
            libro.setTipo(tipo);
            libro.setAnio(anio);
        }
    }

    public void eliminarLibro(int idLibro) {
        Libro libro = buscarLibro(idLibro);

        if (libro != null) {
            libros.remove(libro);
        }
    }
}