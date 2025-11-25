public class Bibliotecario {
    private String nombre;
    private String id;
    private String turno;
    private double salario;
    private Biblioteca biblioteca; // Relación de asociación

    public Bibliotecario(String nombre, String id, String turno, double salario) {
        this.nombre = nombre;
        this.id = id;
        this.turno = turno;
        this.salario = salario;
    }

    // Método para asignar una biblioteca
    public void asignarBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
        System.out.println("Biblioteca '" + biblioteca.getNombre() + "' asignada al bibliotecario " + this.nombre);
    }

    public void mostrarInfo() {
        System.out.println("\n=== PERFIL BIBLIOTECARIO ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Turno: " + turno);
        System.out.println("Salario: $" + salario);
        if (biblioteca != null) {
            System.out.println("Trabaja en: " + biblioteca.getNombre());
        } else {
            System.out.println("Sin biblioteca asignada.");
        }
    }
}