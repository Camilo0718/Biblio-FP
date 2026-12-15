
import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BuscarAutorTest {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");

        // Prueba 1: buscar por una parte del autor
        if (biblioteca.buscarPorAutor("Cervantes").size() == 1) {
            System.out.println("PASS: búsqueda parcial");
        } else {
            throw new AssertionError("Error en búsqueda parcial");
        }

        // Prueba 2: buscar sin distinguir mayúsculas
        if (biblioteca.buscarPorAutor("MIGUEL DE CERVANTES").size() == 1) {
            System.out.println("PASS: búsqueda sin distinguir mayúsculas");
        } else {
            throw new AssertionError("Error en mayúsculas");
        }

        // Prueba 3: autor inexistente
        if (biblioteca.buscarPorAutor("William Shakespeare").isEmpty()) {
            System.out.println("PASS: búsqueda sin resultados");
        } else {
            throw new AssertionError("Error en búsqueda sin resultados");
        }

        System.out.println("Todas las pruebas superadas.");
    }
}
