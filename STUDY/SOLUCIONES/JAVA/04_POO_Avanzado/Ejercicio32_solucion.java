/*
 * EJERCICIO 32 - SOLUCION: Binary Search Tree (BST) - Arbol Binario de Busqueda
 *
 * Implementa:
 * 1. Clase Node con data, left, right
 * 2. Clase BST con insert, search, inOrder, preOrder, postOrder, min, max, height, size
 * 3. Visualizacion del arbol
 * 4. Demostracion de arbol balanceado vs desbalanceado
 */

// ========================================
// CLASE NODE
// ========================================

class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

// ========================================
// CLASE BST
// ========================================

class BST {
    Node root;

    public BST() {
        this.root = null;
    }

    // INSERCION
    public void insert(int value) {
        root = insertRecursive(root, value);
    }

    private Node insertRecursive(Node current, int value) {
        if (current == null) {
            return new Node(value);
        }
        if (value < current.data) {
            current.left = insertRecursive(current.left, value);
        } else if (value > current.data) {
            current.right = insertRecursive(current.right, value);
        }
        return current;
    }

    // BUSQUEDA
    public boolean search(int value) {
        return searchRecursive(root, value);
    }

    private boolean searchRecursive(Node current, int value) {
        if (current == null) {
            return false;
        }
        if (value == current.data) {
            return true;
        }
        if (value < current.data) {
            return searchRecursive(current.left, value);
        } else {
            return searchRecursive(current.right, value);
        }
    }

    // IN-ORDER (izquierda -> raiz -> derecha) - produce orden ascendente
    public void inOrder() {
        inOrderRecursive(root);
        System.out.println();
    }

    private void inOrderRecursive(Node node) {
        if (node != null) {
            inOrderRecursive(node.left);
            System.out.print(node.data + " ");
            inOrderRecursive(node.right);
        }
    }

    // PRE-ORDER (raiz -> izquierda -> derecha)
    public void preOrder() {
        preOrderRecursive(root);
        System.out.println();
    }

    private void preOrderRecursive(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrderRecursive(node.left);
            preOrderRecursive(node.right);
        }
    }

    // POST-ORDER (izquierda -> derecha -> raiz)
    public void postOrder() {
        postOrderRecursive(root);
        System.out.println();
    }

    private void postOrderRecursive(Node node) {
        if (node != null) {
            postOrderRecursive(node.left);
            postOrderRecursive(node.right);
            System.out.print(node.data + " ");
        }
    }

    // MINIMO
    public int min() {
        if (root == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        return minRecursive(root);
    }

    private int minRecursive(Node node) {
        if (node.left == null) {
            return node.data;
        }
        return minRecursive(node.left);
    }

    // MAXIMO
    public int max() {
        if (root == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        return maxRecursive(root);
    }

    private int maxRecursive(Node node) {
        if (node.right == null) {
            return node.data;
        }
        return maxRecursive(node.right);
    }

    // ALTURA
    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node node) {
        if (node == null) {
            return -1;
        }
        int leftHeight = heightRecursive(node.left);
        int rightHeight = heightRecursive(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // TAMANO (numero de nodos)
    public int size() {
        return sizeRecursive(root);
    }

    private int sizeRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + sizeRecursive(node.left) + sizeRecursive(node.right);
    }

    // VISUALIZACION
    public void visualizar() {
        visualizarRecursivo(root, "", true);
    }

    private void visualizarRecursivo(Node node, String prefijo, boolean esUltimo) {
        if (node != null) {
            System.out.println(prefijo + (esUltimo ? "\\-- " : "|-- ") + node.data);
            String nuevoPrefijo = prefijo + (esUltimo ? "    " : "|   ");
            if (node.left != null || node.right != null) {
                if (node.left != null) {
                    visualizarRecursivo(node.left, nuevoPrefijo, node.right == null);
                }
                if (node.right != null) {
                    visualizarRecursivo(node.right, nuevoPrefijo, true);
                }
            }
        }
    }
}

// ========================================
// CLASE PRINCIPAL
// ========================================

public class Ejercicio32_solucion {
    public static void main(String[] args) {
        System.out.println("=== BINARY SEARCH TREE (BST) - ARBOL BINARIO DE BUSQUEDA ===\n");

        // CONSTRUCCION DEL BST
        System.out.println("=== CONSTRUCCION DEL BST ===");
        BST bst = new BST();

        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        for (int valor : valores) {
            System.out.println("Insertando: " + valor);
            bst.insert(valor);
        }

        // VISUALIZACION
        System.out.println("\n=== ESTRUCTURA DEL ARBOL ===");
        bst.visualizar();

        // RECORRIDOS
        System.out.println("\n=== RECORRIDOS ===");
        System.out.print("In-Order (ascendente):    ");
        bst.inOrder();

        System.out.print("Pre-Order (raiz primero): ");
        bst.preOrder();

        System.out.print("Post-Order (raiz ultimo): ");
        bst.postOrder();

        // ESTADISTICAS
        System.out.println("\n=== ESTADISTICAS ===");
        System.out.println("Tamano del arbol: " + bst.size() + " nodos");
        System.out.println("Altura del arbol: " + bst.height() + " niveles");
        System.out.println("Valor minimo: " + bst.min());
        System.out.println("Valor maximo: " + bst.max());

        // BUSQUEDAS
        System.out.println("\n=== BUSQUEDAS ===");
        int[] busquedas = {40, 55, 80, 10};
        for (int valor : busquedas) {
            boolean encontrado = bst.search(valor);
            System.out.println("Existe " + valor + "? " + encontrado +
                             (encontrado ? " (si)" : " (no)"));
        }

        // ARBOL DESBALANCEADO
        System.out.println("\n=== ARBOL DESBALANCEADO ===");
        BST bstDesbalanceado = new BST();
        System.out.println("Insertando en orden: 1, 2, 3, 4, 5");
        for (int i = 1; i <= 5; i++) {
            bstDesbalanceado.insert(i);
        }

        System.out.println("\nEstructura:");
        bstDesbalanceado.visualizar();

        System.out.println("\nAltura: " + bstDesbalanceado.height() + " (desbalanceado)");
        System.out.println("Nota: Un arbol balanceado de 5 nodos tendria altura 2");

        // COMPARACION: BALANCEADO VS DESBALANCEADO
        System.out.println("\n=== COMPARACION: BALANCEADO VS DESBALANCEADO ===");

        BST balanceado = new BST();
        balanceado.insert(50);
        balanceado.insert(25);
        balanceado.insert(75);
        balanceado.insert(12);
        balanceado.insert(37);
        balanceado.insert(62);
        balanceado.insert(87);

        System.out.println("Arbol BALANCEADO (7 nodos):");
        balanceado.visualizar();
        System.out.println("Altura: " + balanceado.height());

        System.out.println("\nArbol DESBALANCEADO (7 nodos):");
        bstDesbalanceado.insert(6);
        bstDesbalanceado.insert(7);
        bstDesbalanceado.visualizar();
        System.out.println("Altura: " + bstDesbalanceado.height());
    }
}
