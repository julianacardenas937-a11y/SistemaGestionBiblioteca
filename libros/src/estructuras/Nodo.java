package estructuras;

import modelo.Libro;

/**
 * Nodo del árbol binario de búsqueda.
 */
public class Nodo {

    public Libro libro;
    public Nodo izquierda;
    public Nodo derecha;

    public Nodo(Libro libro) {
        this.libro = libro;
    }
}