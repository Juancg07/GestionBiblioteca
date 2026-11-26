package modelo;

public class Libro {

    private int idLibro;
    private String titulo;
    private String autor;
    private String ubicacion;
    private String edicion;
    private int numeroPaginas;
    private String sinopsis;
    private String tipo;
    private int anio;

    public Libro(int idLibro, String titulo, String autor,
                 String ubicacion, String edicion, int numeroPaginas,
                 String sinopsis, String tipo, int anio) {

        this.idLibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.ubicacion = ubicacion;
        this.edicion = edicion;
        this.numeroPaginas = numeroPaginas;
        this.sinopsis = sinopsis;
        this.tipo = tipo;
        this.anio = anio;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
}