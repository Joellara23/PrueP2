public class Libro extends Recurso {
    private int numeroPaginas;
    private String editorial;

    // Constructor por parámetros
    public Libro(String titulo, String autor, String isbn, double precio, String disponible, int numeroPaginas, String editorial) {
        super(titulo, autor, isbn, precio, disponible);
        this.numeroPaginas = numeroPaginas;
        this.editorial = editorial;
    }

    // Getters y Setters
    public int getNumeroPaginas() { return numeroPaginas; }
    public void setNumeroPaginas(int numeroPaginas) { this.numeroPaginas = numeroPaginas; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    // Sobrescritura manual (sin @Override obligatorio, estilo tu código)
    public void mostrarInfo() {
        System.out.println("\n--- Tipo: LIBRO ---");
        super.mostrarInfo(); // Llama al padre
        System.out.println("  Número de Páginas: " + numeroPaginas);
        System.out.println("  Editorial: " + editorial);
    }
}