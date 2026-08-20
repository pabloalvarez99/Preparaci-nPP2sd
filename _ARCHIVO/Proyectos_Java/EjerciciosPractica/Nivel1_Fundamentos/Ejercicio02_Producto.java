package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 02: CLASE PRODUCTO
 * ============================================
 *
 * OBJETIVO: Practicar métodos con lógica y validaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Producto con atributos PRIVADOS:
 *    - codigo (String)
 *    - nombre (String)
 *    - precio (double)
 *    - stock (int)
 *
 * 2. Implementar:
 *    - Constructor con todos los parámetros
 *    - Getters y Setters
 *    - Método aplicarDescuento(double porcentaje):
 *      * Reduce el precio según el porcentaje (ej: 10% = precio * 0.90)
 *      * Si porcentaje < 0 o > 100, no hacer nada
 *    - Método aumentarStock(int cantidad):
 *      * Aumenta el stock. Si cantidad es negativa, no hacer nada.
 *    - Método vender(int cantidad):
 *      * Reduce el stock si hay suficiente
 *      * Retorna true si se pudo vender, false si no hay stock suficiente
 *    - Método getValorInventario():
 *      * Retorna precio * stock
 *    - toString()
 *
 * 3. En el main:
 *    - Crear producto "Laptop" con precio 1000 y stock 10
 *    - Aplicar descuento del 15%
 *    - Vender 3 unidades
 *    - Intentar vender 20 unidades (debe fallar)
 *    - Mostrar valor del inventario final
 *
 * SALIDA ESPERADA:
 * Producto inicial: Laptop - $1000.0 - Stock: 10
 * Después de 15% descuento: Laptop - $850.0
 * Venta de 3 unidades: exitosa
 * Stock actual: 7
 * Intento vender 20: fallido (stock insuficiente)
 * Valor inventario: $5950.0
 */

public class Ejercicio02_Producto {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Producto
public class Producto{
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    public Producto(String codigo, String nombre;)
}