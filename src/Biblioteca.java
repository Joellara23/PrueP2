import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private String direccion;
    private String telefono;
    private int capacidad;
    // Lista de recursos (Polimorfismo: guarda Libros y Revistas)
    private List<Recurso> listaRecursos;

    public Biblioteca(String nombre, String direccion, String telefono, int capacidad) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.capacidad = capacidad;
        this.listaRecursos = new ArrayList<>(); // Inicializar lista vacía
    }

    // Método para agregar recursos (verificando capacidad)
    public void agregarRecurso(Recurso recurso) {
        if (listaRecursos.size() < capacidad) {
            listaRecursos.add(recurso);
            System.out.println("Recurso '" + recurso.getTitulo() + "' agregado a la biblioteca.");
        } else {
            System.out.println("Error: La biblioteca ha alcanzado su capacidad máxima.");
        }
    }

    // Getters necesarios para el Main
    public String getNombre() { return nombre; }
    public List<Recurso> getListaRecursos() { return listaRecursos; }

    public void mostrarInfoBiblioteca() {
        System.out.println("\n=== INFORMACIÓN DE LA BIBLIOTECA ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Capacidad: " + listaRecursos.size() + "/" + capacidad);
    }
}
