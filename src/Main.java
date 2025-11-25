import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("      SISTEMA DE GESTIÓN BIBLIOTECARIA");
        System.out.println("===========================================");

        // 1. Crear instancias de Recursos (Libros y Revistas)
        Libro libro1 = new Libro("Java a Fondo", "Pablo Sznajdleder", "978-987", 45.50, "Si", 350, "Alfaomega");
        Libro libro2 = new Libro("Clean Code", "Robert C. Martin", "978-013", 50.00, "NO", 464, "Prentice Hall");
        Revista revista1 = new Revista("National Geographic", "Varios", "ISSN-001", 12.00, "Si", 150, "Octubre 2023");
        Revista revista2 = new Revista("Muy Interesante", "Varios", "ISSN-002", 8.50, "Si", 295, "Noviembre 2023");

        // 2. Crear instancia de Biblioteca
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Central UDLA", "Av. Granados", "555-1234", 100);

        // 3. Crear instancia de Bibliotecario
        Bibliotecario miBibliotecario = new Bibliotecario("Juan Pérez", "B-001", "Matutino", 800.00);

        // 4. Demostrar interacción: Agregar recursos a la biblioteca
        System.out.println("\n--- Agregando Recursos ---");
        miBiblioteca.agregarRecurso(libro1);
        miBiblioteca.agregarRecurso(libro2);
        miBiblioteca.agregarRecurso(revista1);
        miBiblioteca.agregarRecurso(revista2);

        // 5. Demostrar interacción: Asignar biblioteca al bibliotecario
        System.out.println("\n--- Asignando Personal ---");
        miBibliotecario.asignarBiblioteca(miBiblioteca);

        // 6. Imprimir detalles generales para verificar
        miBiblioteca.mostrarInfoBiblioteca();
        miBibliotecario.mostrarInfo();

        // 7. Imprimir solo los recursos de tipo Libro
        // Nota: Usamos instanceof, que es la forma estándar de saber el tipo en una lista polimórfica
        System.out.println("\n===========================================");
        System.out.println("      REPORTES: SOLO LIBROS");
        System.out.println("===========================================");
        List<Recurso> todosLosRecursos = miBiblioteca.getListaRecursos();

        for (Recurso r : todosLosRecursos) {
            if (r instanceof Libro) {
                r.mostrarInfo();
            }
        }

        // 8. Imprimir solo los recursos de tipo Revista
        System.out.println("\n===========================================");
        System.out.println("      REPORTES: SOLO REVISTAS");
        System.out.println("===========================================");

        for (Recurso r : todosLosRecursos) {
            if (r instanceof Revista) {
                r.mostrarInfo();
            }
        }

        System.out.println("\nFin del programa.");
    }
}