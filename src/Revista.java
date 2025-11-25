public class Revista extends Recurso {
    private int numeroEdicion;
    private String mesPublicacion;

    // Constructor por parámetros
    public Revista(String titulo, String autor, String isbn, double precio, String disponible, int numeroEdicion, String mesPublicacion) {
        super(titulo, autor, isbn, precio, disponible);
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
    }

    // Getters y Setters
    public int getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(int numeroEdicion) { this.numeroEdicion = numeroEdicion; }

    public String getMesPublicacion() { return mesPublicacion; }
    public void setMesPublicacion(String mesPublicacion) { this.mesPublicacion = mesPublicacion; }

    // Sobrescritura manual
    public void mostrarInfo() {
        System.out.println("\n--- Tipo: REVISTA ---");
        super.mostrarInfo();
        System.out.println("  Número de Edición: " + numeroEdicion);
        System.out.println("  Mes de Publicación: " + mesPublicacion);
    }
}