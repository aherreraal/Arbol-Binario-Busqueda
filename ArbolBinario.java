package arbolbinariobusqueda;


public class ArbolBinario {
    Nodo raiz;
    
     public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.valor) {
            actual.izquierda = insertarRecursivo(actual.izquierda, valor);
        } else if (valor > actual.valor) {
            actual.derecha = insertarRecursivo(actual.derecha, valor);
        }

        return actual;
    }

    public void eliminar(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }

    private Nodo eliminarRecursivo(Nodo actual, int valor) {
        if (actual == null) {
            return null;
        }

        if (valor < actual.valor) {
            actual.izquierda = eliminarRecursivo(actual.izquierda, valor);
        } else if (valor > actual.valor) {
            actual.derecha = eliminarRecursivo(actual.derecha, valor);
        } else {
            if (actual.izquierda == null && actual.derecha == null) {
                return null;
            }
            if (actual.izquierda == null) {
                return actual.derecha;
            }
            if (actual.derecha == null) {
                return actual.izquierda;
            }

            Nodo sucesor = encontrarMinimo(actual.derecha);
            actual.valor = sucesor.valor;
            actual.derecha = eliminarRecursivo(actual.derecha, sucesor.valor);
        }
        return actual;
    }

    private Nodo encontrarMinimo(Nodo actual) {
        while (actual.izquierda != null) {
            actual = actual.izquierda;
        }
        return actual;
    }
}
