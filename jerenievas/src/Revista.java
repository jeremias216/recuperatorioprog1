public class Revista extends Publicacion {
    private int numeroEdicion;

    public Revista(String titulo, int anioPublicacion, int numeroEdicion) {
        super(titulo, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String mostrarDatos() {
        return "Revista: " + getTitulo() + " – Edición N° " + numeroEdicion + " – Año: " + getAnioPublicacion();
    }

    public String tipoPrestamo() {
        return "Préstamo por 7 días";
    }
}
