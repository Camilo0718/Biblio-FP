
package biblioteca;

import java.util.List;
import java.util.Scanner;

/** Interfaz de consola. */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.agregar("Don Quijote de la Mancha", "Miguel de Cervantes");
        biblioteca.agregar("La metamorfosis", "Franz Kafka");

        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Biblioteca-FP v1.3 ===");
                System.out.println("1. Listar libros\n2. Añadir libro\n3. Prestar libro\n4. Devolver libro\n5. Eliminar libro\n6. Buscar por título\n7. Buscar por autor\n8. Listar libros disponibles\n9. Listar libros prestados\n0. Salir");
                System.out.print("Opción: ");

                if (!entrada.hasNextLine()) return;
                String opcion = entrada.nextLine().strip();

                try {
                    switch (opcion) {
                        case "1" -> {
                            if (biblioteca.listar().isEmpty()) System.out.println("Catálogo vacío.");
                            for (Libro libro : biblioteca.listar()) {
                                String estado = libro.disponible() ? "Disponible" : "Prestado a " + libro.prestatario();
                                System.out.printf("%d | %s | %s | %s%n", libro.id(), libro.titulo(), libro.autor(), estado);
                            }
                        }
                        case "2" -> {
                            String titulo = leer(entrada, "Título: ");
                            String autor = leer(entrada, "Autor: ");
                            Libro libro = biblioteca.agregar(titulo, autor);
                            System.out.println("Libro añadido. ID: " + libro.id());
                        }
                        case "3" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            String persona = leer(entrada, "Nombre del prestatario: ");
                            System.out.println(biblioteca.prestar(id, persona) ? "Préstamo registrado." : "Libro inexistente o no disponible.");
                        }
                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.devolver(id) ? "Devolución registrada." : "Libro inexistente o no prestado.");
                        }
                        case "5" -> {
                            int id = Integer.parseInt(leer(entrada, "ID: "));
                            System.out.println(biblioteca.eliminar(id) ? "Libro eliminado." : "Libro inexistente o prestado.");
                        }
                        case "6" -> {
                            String texto = leer(entrada, "Título que desea buscar: ");
                            List<Libro> encontrados = biblioteca.buscarPorTitulo(texto);

                            if (encontrados.isEmpty()) {
                                System.out.println("No se encontraron libros.");
                            } else {
                                for (Libro libro : encontrados) {
                                    String estado = libro.disponible()
                                            ? "Disponible"
                                            : "Prestado a " + libro.prestatario();

                                    System.out.printf("%d | %s | %s | %s%n",
                                            libro.id(), libro.titulo(), libro.autor(), estado);
                                }
                            }
                        }
                        case "7" -> {
                            String texto = leer(entrada, "Autor que desea buscar: ");
                            List<Libro> encontrados = biblioteca.buscarPorAutor(texto);

                            if (encontrados.isEmpty()) {
                                System.out.println("No se encontraron libros.");
                            } else {
                                for (Libro libro : encontrados) {
                                    String estado = libro.disponible()
                                            ? "Disponible"
                                            : "Prestado a " + libro.prestatario();

                                    System.out.printf("%d | %s | %s | %s%n",
                                            libro.id(), libro.titulo(), libro.autor(), estado);
                                }
                            }
                        }
                        case "8" -> {
                            List<Libro> disponibles = biblioteca.listarDisponibles();

                            if (disponibles.isEmpty()) {
                                System.out.println("No hay libros disponibles.");
                            } else {
                                System.out.println("=== Libros disponibles ===");
                                for (Libro libro : disponibles) {
                                    System.out.printf("%d | %s | %s | Disponible%n",
                                            libro.id(), libro.titulo(), libro.autor());
                                }
                            }
                        }
                        case "9" -> {
                            List<Libro> prestados = biblioteca.listarPrestados();

                            if (prestados.isEmpty()) {
                                System.out.println("No hay libros prestados.");
                            } else {
                                System.out.println("=== Libros prestados ===");
                                for (Libro libro : prestados) {
                                    System.out.printf("%d | %s | %s | Prestado a %s%n",
                                            libro.id(), libro.titulo(), libro.autor(), libro.prestatario());
                                }
                            }
                        }
                        case "0" -> {
                            System.out.println("Hasta pronto.");
                            return;
                        }
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada no válida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) {
                    return;
                }
            }
        }
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine();
    }
}
