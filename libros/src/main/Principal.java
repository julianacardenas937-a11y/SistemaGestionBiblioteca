package main;

import modelo.Libro;
import estructuras.ArbolBinarioBusqueda;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal con menú interactivo.
 */
public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBinarioBusqueda biblioteca = new ArbolBinarioBusqueda();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro por ISBN");
            System.out.println("3. Listar libros");
            System.out.println("4. Buscar libros por rango de años");
            System.out.println("5. Estadísticas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            try {

                switch (opcion) {

                    case 1:
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine();

                        System.out.print("Título: ");
                        String titulo = sc.nextLine();

                        System.out.print("Autor: ");
                        String autor = sc.nextLine();

                        System.out.print("Año: ");
                        int anio = sc.nextInt();

                        biblioteca.insertar(new Libro(isbn, titulo, autor, anio));
                        System.out.println("Libro agregado.");
                        break;

                    case 2:
                        System.out.print("ISBN a buscar: ");
                        String buscarIsbn = sc.nextLine();
                        Libro libro = biblioteca.buscar(buscarIsbn);

                        if (libro != null)
                            System.out.println(libro);
                        else
                            System.out.println("No encontrado.");
                        break;

                    case 3:
                        biblioteca.listar();
                        break;

                    case 4:
                        System.out.print("Año mínimo: ");
                        int min = sc.nextInt();
                        System.out.print("Año máximo: ");
                        int max = sc.nextInt();

                        List<Libro> lista = biblioteca.buscarPorRangoAnio(min, max);
                        lista.forEach(System.out::println);
                        break;

                    case 5:
                        System.out.println("Total libros: " + biblioteca.contarLibros());
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error en la entrada de datos.");
                sc.nextLine();
            }

        } while (opcion != 0);

        sc.close();
    }
}