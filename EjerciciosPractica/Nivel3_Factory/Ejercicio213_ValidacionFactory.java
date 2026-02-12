package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 213: FACTORY DE VALIDADORES
 * ============================================
 *
 * OBJETIVO: Crear validadores desde descripción (tipo|criterio).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Validador con:
 *    - boolean validar(String valor)
 *    - String getMensajeError()
 *    - String getTipo()
 *
 * 2. Crear implementaciones:
 *    - ValidadorLongitud: min, max (constructor)
 *    - ValidadorEmail: regex simple (contiene @ y .)
 *    - ValidadorNumerico: solo dígitos
 *    - ValidadorRango: min, max para número
 *
 * 3. Crear ValidadorFactory:
 *    - fromString(String spec): "LONGITUD|5|20" o "EMAIL" o "NUMERICO" o "RANGO|0|100"
 *    - Retorna Validador según prefijo
 *
 * 4. Crear Formulario con:
 *    - ArrayList<Validador> validadores
 *    - agregarValidador(Validador v)
 *    - validar(String valor): ejecutar todos, retornar primer error o null
 *
 * 5. En el main:
 *    - Formulario con LONGITUD 2-10 y EMAIL, validar "a" y "user@mail.com"
 *
 * SALIDA ESPERADA:
 * "a" -> Error: Longitud debe estar entre 2 y 10
 * "user@mail.com" -> Válido
 */

public class Ejercicio213_ValidacionFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Validador, implementaciones, ValidadorFactory, Formulario
