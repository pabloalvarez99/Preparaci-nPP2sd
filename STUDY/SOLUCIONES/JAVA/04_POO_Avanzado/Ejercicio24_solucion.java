import java.util.ArrayList;
import java.util.EmptyStackException;

public class Ejercicio24_solucion {

    // --- Clase generica Stack<T> ---
    static class Stack<T> {
        private ArrayList<T> elementos;

        public Stack() {
            elementos = new ArrayList<>();
        }

        public void push(T elemento) {
            elementos.add(elemento);
        }

        public T pop() {
            if (isEmpty()) {
                throw new EmptyStackException();
            }
            return elementos.remove(elementos.size() - 1);
        }

        public T peek() {
            if (isEmpty()) {
                throw new EmptyStackException();
            }
            return elementos.get(elementos.size() - 1);
        }

        public boolean isEmpty() {
            return elementos.isEmpty();
        }

        public int size() {
            return elementos.size();
        }

        public void clear() {
            elementos.clear();
        }

        @Override
        public String toString() {
            return elementos.toString();
        }
    }

    // Validar parentesis balanceados
    public static boolean validarParentesis(String expresion) {
        Stack<Character> stack = new Stack<>();

        for (char c : expresion.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    // Invertir String usando Stack
    public static String invertirString(String texto) {
        Stack<Character> stack = new Stack<>();
        for (char c : texto.toCharArray()) {
            stack.push(c);
        }
        StringBuilder resultado = new StringBuilder();
        while (!stack.isEmpty()) {
            resultado.append(stack.pop());
        }
        return resultado.toString();
    }

    // Evaluar expresion en notacion postfija (Reverse Polish Notation)
    public static int evaluarPostfijo(String expresion) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expresion.split(" ");

        for (String token : tokens) {
            switch (token) {
                case "+":
                    int b1 = stack.pop();
                    int a1 = stack.pop();
                    stack.push(a1 + b1);
                    break;
                case "-":
                    int b2 = stack.pop();
                    int a2 = stack.pop();
                    stack.push(a2 - b2);
                    break;
                case "*":
                    int b3 = stack.pop();
                    int a3 = stack.pop();
                    stack.push(a3 * b3);
                    break;
                case "/":
                    int b4 = stack.pop();
                    int a4 = stack.pop();
                    stack.push(a4 / b4);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
                    break;
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        System.out.println("=== STACK (PILA) - ESTRUCTURA LIFO ===\n");

        // === OPERACIONES BASICAS ===
        System.out.println("=== OPERACIONES BASICAS ===");
        Stack<String> pila = new Stack<>();

        System.out.println("Push: A");
        pila.push("A");
        System.out.println("Push: B");
        pila.push("B");
        System.out.println("Push: C");
        pila.push("C");
        System.out.println("Push: D");
        pila.push("D");
        System.out.println();

        System.out.println("Estado actual: " + pila + " (tope: " + pila.peek() + ")");
        System.out.println("Tamano: " + pila.size());
        System.out.println("Tope (peek): " + pila.peek());
        System.out.println();

        System.out.println("Pop: " + pila.pop());
        System.out.println("Pop: " + pila.pop());
        System.out.println();

        System.out.println("Estado actual: " + pila + " (tope: " + pila.peek() + ")");
        System.out.println("Tamano: " + pila.size());
        System.out.println();

        // === VALIDACION DE PARENTESIS ===
        System.out.println("=== VALIDACION DE PARENTESIS ===");
        String[] expresiones = {"()", "()[]{}", "(]", "([)]", "{[]}", "((("};
        for (String exp : expresiones) {
            String resultado = validarParentesis(exp) ? "BALANCEADO" : "NO BALANCEADO";
            System.out.println("\"" + exp + "\" -> " + resultado);
        }
        System.out.println();

        // === INVERTIR STRING ===
        System.out.println("=== INVERTIR STRING ===");
        String texto1 = "Java";
        String texto2 = "Stack";
        System.out.println("Original: \"" + texto1 + "\"");
        System.out.println("Invertido: \"" + invertirString(texto1) + "\"");
        System.out.println();
        System.out.println("Original: \"" + texto2 + "\"");
        System.out.println("Invertido: \"" + invertirString(texto2) + "\"");
        System.out.println();

        // === EVALUACION POSTFIJA ===
        System.out.println("=== EVALUACION POSTFIJA ===");

        String exp1 = "5 3 +";
        System.out.println("Expresion: \"" + exp1 + "\"");
        System.out.println("Resultado: " + evaluarPostfijo(exp1));
        System.out.println();

        String exp2 = "5 3 + 2 *";
        System.out.println("Expresion: \"" + exp2 + "\"");
        System.out.println("Resultado: " + evaluarPostfijo(exp2));
        System.out.println();

        String exp3 = "10 5 / 2 +";
        System.out.println("Expresion: \"" + exp3 + "\"");
        System.out.println("Resultado: " + evaluarPostfijo(exp3));
    }
}
