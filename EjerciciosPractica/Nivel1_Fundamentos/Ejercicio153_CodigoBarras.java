package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 153: CÓDIGO DE BARRAS (EAN-13 SIMPLIFICADO)
 * ============================================
 *
 * OBJETIVO: Validar y obtener información de código de 13 dígitos.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase CodigoBarras con atributo PRIVADO:
 *    - codigo (String) - exactamente 13 dígitos
 *
 * 2. Implementar:
 *    - Constructor(String codigo): solo aceptar si esValido(codigo)
 *    - Método estático boolean esValido(String s):
 *      * 13 caracteres, todos dígitos
 *      * Dígito de control: último dígito debe cumplir algoritmo EAN-13
 *      * (sumar posiciones impares*1 + pares*3, módulo 10, dígito = (10 - resto) % 10)
 *    - getPais(): primeros 3 dígitos (ej. "780" Chile)
 *    - getEmpresa(): dígitos 4-8 (simulado)
 *    - getProducto(): dígitos 9-12
 *    - getDigitoControl(): último dígito
 *    - toString(): codigo con guiones opcionales para lectura
 *
 * 3. En el main:
 *    - Crear código válido (calcular dígito control para 780123456789?)
 *    - Mostrar país, empresa, producto
 *
 * SALIDA ESPERADA:
 * Código: 7-801234-56789-2
 * País: 780 | Empresa: 12345 | Producto: 6789
 * Válido: true
 */

public class Ejercicio153_CodigoBarras {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase CodigoBarras
