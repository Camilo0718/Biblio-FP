
import biblioteca.Biblioteca;
import biblioteca.Libro;
import java.util.List;

public class DisponibilidadTest {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregar("Don Quijote", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");

        biblioteca.prestar(2, "Ana");

        List<Libro> disponibles = biblioteca.listarDisponibles();
        List<Libro> prestados = biblioteca.listarPrestados();

        if (disponibles.size() == 1 && disponibles.get(0).id() == 1) {
            System.out.println("PASS: se muestran los libros disponibles");
        } else {
            throw new AssertionError("ERROR: filtro de libros disponibles");
        }

        if (prestados.size() == 1 && prestados.get(0).id() == 2) {
            System.out.println("PASS: se muestran los libros prestados");
        } else {
            throw new AssertionError("ERROR: filtro de libros prestados");
        }

        if (disponibles.get(0).id() != prestados.get(0).id()) {
            System.out.println("PASS: las listas no mezclan libros");
        } else {
            throw new AssertionError("ERROR: las listas mezclan libros");
        }

        System.out.println("Todas las pruebas superadas.");
    }
}
