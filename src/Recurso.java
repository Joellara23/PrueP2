public class Recurso {
    private String titulo;
    private String autor;
    private String isbn;
    private double precio;
    private String disponible; // "Si" o "NO" según el PDF

    // Constructor
    public Recurso(String titulo, String autor, String isbn, double precio, String disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.precio = precio;
        this.disponible = disponible;
    }

    // Getters y Setters (Como pide el PDF)
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getDisponible() { return disponible; }
    public void setDisponible(String disponible) { this.disponible = disponible; }

    // Método mostrarInfo (Estilo Persona.java)
    public void mostrarInfo() {
        System.out.println("  Título: " + titulo);
        System.out.println("  Autor: " + autor);
        System.out.println("  ISBN: " + isbn);
        System.out.println("  Precio: $" + precio);
        System.out.println("  Disponible: " + disponible);
    }
}