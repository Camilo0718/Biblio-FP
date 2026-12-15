import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BuscarTituloTest {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");

        // Prueba 1: buscar por una parte del título
        if (biblioteca.buscarPorTitulo("Quijote").size() == 1) {
            System.out.println("PASS: búsqueda parcial");
        } else {
            throw new AssertionError("Error en búsqueda parcial");
        }

        // Prueba 2: buscar sin distinguir mayúsculas
        if (biblioteca.buscarPorTitulo("DON QUIJOTE").size() == 1) {
            System.out.println("PASS: búsqueda sin distinguir mayúsculas");
        } else {
            throw new AssertionError("Error en mayúsculas");
        }

        // Prueba 3: buscar un libro inexistente
        if (biblioteca.buscarPorTitulo("El Principito").isEmpty()) {
            System.out.println("PASS: búsqueda sin resultados");
        } else {
            throw new AssertionError("Error en búsqueda sin resultados");
        }

        System.out.println("Todas las pruebas superadas.");
    }
}
