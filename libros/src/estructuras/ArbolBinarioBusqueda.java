package estructuras;

import modelo.Libro;
import java.util.ArrayList;
import java.util.List;

/**
 * Árbol Binario de Búsqueda organizado por ISBN.
 */
public class ArbolBinarioBusqueda {

    private Nodo raiz;

    /**
     * Inserta un libro en el árbol.
     */
    public void insertar(Libro libro) {
        raiz = insertarRec(raiz, libro);
    }

    private Nodo insertarRec(Nodo nodo, Libro libro) {
        if (nodo == null) {
            return new Nodo(libro);
        }

        if (libro.getIsbn().compareTo(nodo.libro.getIsbn()) < 0) {
            nodo.izquierda = insertarRec(nodo.izquierda, libro);
        } else if (libro.getIsbn().compareTo(nodo.libro.getIsbn()) > 0) {
            nodo.derecha = insertarRec(nodo.derecha, libro);
        }

        return nodo;
    }

    /**
     * Busca un libro por ISBN.
     */
    public Libro buscar(String isbn) {
        return buscarRec(raiz, isbn);
    }

    private Libro buscarRec(Nodo nodo, String isbn) {
        if (nodo == null) return null;

        int comparacion = isbn.compareTo(nodo.libro.getIsbn());

        if (comparacion == 0) return nodo.libro;
        if (comparacion < 0) return buscarRec(nodo.izquierda, isbn);
        return buscarRec(nodo.derecha, isbn);
    }

    /**
     * Lista libros en orden.
     */
    public void listar() {
        inOrden(raiz);
    }

    private void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierda);
            System.out.println(nodo.libro);
            inOrden(nodo.derecha);
        }
    }

    /**
     * Buscar libros por rango de años.
     */
    public List<Libro> buscarPorRangoAnio(int min, int max) {
        List<Libro> lista = new ArrayList<>();
        buscarRangoRec(raiz, min, max, lista);
        return lista;
    }

    private void buscarRangoRec(Nodo nodo, int min, int max, List<Libro> lista) {
        if (nodo != null) {
            buscarRangoRec(nodo.izquierda, min, max, lista);

            if (nodo.libro.getAnio() >= min && nodo.libro.getAnio() <= max) {
                lista.add(nodo.libro);
            }

            buscarRangoRec(nodo.derecha, min, max, lista);
        }
    }

    /**
     * Estadísticas del catálogo.
     */
    public int contarLibros() {
        return contarRec(raiz);
    }

    private int contarRec(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarRec(nodo.izquierda) + contarRec(nodo.derecha);
    }
}