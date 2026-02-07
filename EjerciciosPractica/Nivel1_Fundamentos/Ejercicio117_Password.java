package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 117: CLASE PASSWORD
 * ============================================
 *
 * OBJETIVO: Validación y fortaleza de contraseñas.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Password con atributo PRIVADO:
 *    - valor (String) - solo almacenar si cumple reglas
 *
 * 2. Implementar:
 *    - Constructor(String valor): solo asigna si esValida(valor)
 *    - Método estático boolean esValida(String s):
 *      * Mínimo 8 caracteres
 *      * Al menos una mayúscula, una minúscula y un número
 *      * Opcional: un carácter especial (!@#$%^&*)
 *    - setValor(String nuevo): solo si esValida(nuevo), retorna boolean
 *    - getFortaleza(): "Debil" (<8 o sin variedad), "Media", "Fuerte"
 *    - getMascara(): retorna "********" (misma longitud que valor)
 *    - coincide(String otra): comparar con valor
 *    - toString(): no mostrar valor real, solo "Password [longitud=N, fortaleza=X]"
 *
 * 3. En el main:
 *    - Crear password válida "MiClave123"
 *    - Intentar crear "corto" (inválida)
 *    - Mostrar fortaleza y máscara
 *
 * SALIDA ESPERADA:
 * Password [longitud=10, fortaleza=Fuerte]
 * Máscara: **********
 * "corto" no es válida: false
 */

public class Ejercicio117_Password {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Password
