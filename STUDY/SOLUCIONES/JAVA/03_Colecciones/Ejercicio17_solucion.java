/*
 * ========================================
 * EJERCICIO 17: Introduccion al Concepto de Nodo
 * DIFICULTAD: (Avanzado)
 * ========================================
 *
 * OBJETIVO:
 * Entender el concepto fundamental de NODO: un objeto que contiene datos
 * y una referencia a otro objeto del mismo tipo. Esta es la base para
 * estructuras de datos como listas enlazadas, arboles y grafos.
 */

class NodoSimple {
    private int dato;
    private NodoSimple siguiente;

    public NodoSimple(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public NodoSimple getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoSimple siguiente) {
        this.siguiente = siguiente;
    }
}

class CadenaDeNodos {
    private NodoSimple primero;

    public CadenaDeNodos() {
        this.primero = null;
    }

    public void agregarAlInicio(int dato) {
        NodoSimple nuevo = new NodoSimple(dato);
        nuevo.setSiguiente(primero);
        primero = nuevo;
    }

    public void agregarAlFinal(int dato) {
        NodoSimple nuevo = new NodoSimple(dato);
        if (primero == null) {
            primero = nuevo;
            return;
        }
        NodoSimple actual = primero;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }
        actual.setSiguiente(nuevo);
    }

    public void imprimir() {
        NodoSimple actual = primero;
        StringBuilder sb = new StringBuilder();
        while (actual != null) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(actual.getDato());
            actual = actual.getSiguiente();
        }
        System.out.println("Cadena actual: " + sb.toString());
    }

    public int contar() {
        int count = 0;
        NodoSimple actual = primero;
        while (actual != null) {
            count++;
            actual = actual.getSiguiente();
        }
        return count;
    }

    public boolean buscar(int dato) {
        NodoSimple actual = primero;
        while (actual != null) {
            if (actual.getDato() == dato) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public int obtener(int indice) {
        NodoSimple actual = primero;
        int i = 0;
        while (actual != null) {
            if (i == indice) {
                return actual.getDato();
            }
            i++;
            actual = actual.getSiguiente();
        }
        throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
    }

    public void eliminarPrimero() {
        if (primero != null) {
            primero = primero.getSiguiente();
        }
    }

    public void imprimirConFlechas() {
        NodoSimple actual = primero;
        StringBuilder sb = new StringBuilder();
        while (actual != null) {
            sb.append(actual.getDato());
            sb.append(" -> ");
            actual = actual.getSiguiente();
        }
        sb.append("null");
        System.out.println("Visualizacion: " + sb.toString());
    }
}

public class Ejercicio17_solucion {
    public static void main(String[] args) {
        System.out.println("====== Cadena de Nodos ======");
        System.out.println();

        CadenaDeNodos cadena = new CadenaDeNodos();

        System.out.println("Agregando al inicio: 30");
        cadena.agregarAlInicio(30);
        System.out.println("Agregando al inicio: 20");
        cadena.agregarAlInicio(20);
        System.out.println("Agregando al inicio: 10");
        cadena.agregarAlInicio(10);

        System.out.println();
        cadena.imprimir();

        System.out.println();
        System.out.println("Agregando al final: 40");
        cadena.agregarAlFinal(40);
        System.out.println("Agregando al final: 50");
        cadena.agregarAlFinal(50);

        System.out.println();
        cadena.imprimir();
        cadena.imprimirConFlechas();

        System.out.println();
        System.out.println("Total de nodos: " + cadena.contar());

        System.out.println();
        System.out.println("Esta el 30? " + cadena.buscar(30));
        System.out.println("Esta el 100? " + cadena.buscar(100));

        System.out.println();
        System.out.println("Dato en indice 0: " + cadena.obtener(0));
        System.out.println("Dato en indice 2: " + cadena.obtener(2));
        System.out.println("Dato en indice 4: " + cadena.obtener(4));

        System.out.println();
        System.out.println("Eliminando el primer nodo...");
        cadena.eliminarPrimero();
        System.out.print("Cadena despues de eliminar: ");
        // Print without label since imprimir() adds "Cadena actual: "
        NodoSimple actual = null;
        // Use imprimir and imprimirConFlechas for consistency
        cadena.imprimir();
        cadena.imprimirConFlechas();
    }
}
