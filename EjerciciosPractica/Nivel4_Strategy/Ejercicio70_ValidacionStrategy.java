package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 70: STRATEGY DE VALIDACIÓN
 * ============================================
 *
 * OBJETIVO: Patrón Strategy para distintas reglas de validación.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ValidacionStrategy con:
 *    - boolean validar(String valor)
 *    - String getMensajeError()
 *    - String getNombre()
 *
 * 2. Crear implementaciones:
 *
 *    ValidacionEmail:
 *    - Debe contener @ y al menos un punto después de @
 *    - getNombre(): "Email"
 *
 *    ValidacionDNI:
 *    - Exactamente 8 dígitos (o 7 u 8)
 *    - getNombre(): "DNI"
 *
 *    ValidacionPassword:
 *    - Mínimo 8 caracteres, al menos una mayúscula y un número
 *    - getNombre(): "Contraseña"
 *
 *    ValidacionTelefono:
 *    - 9 dígitos (opcional + al inicio)
 *    - getNombre(): "Teléfono"
 *
 *    ValidacionNoVacio:
 *    - No null, no vacío, sin solo espacios
 *    - getNombre(): "No vacío"
 *
 * 3. Crear clase Formulario (Contexto):
 *    - Atributo: ValidacionStrategy estrategia
 *    - setEstrategia(ValidacionStrategy e)
 *    - validarCampo(String valor): delega a estrategia, retorna boolean
 *    - si no válido, imprimir getMensajeError()
 *
 * 4. En el main:
 *    - Crear Formulario
 *    - Probar cada estrategia con valores válidos e inválidos
 *    - Mostrar resultado de validación
 *
 * SALIDA ESPERADA:
 * === VALIDACIÓN EMAIL ===
 * "user@mail.com" -> Válido
 * "invalid" -> Inválido: Debe contener @ y dominio
 *
 * === VALIDACIÓN DNI ===
 * "12345678" -> Válido
 * "123" -> Inválido: DNI debe tener 7 u 8 dígitos
 *
 * === VALIDACIÓN PASSWORD ===
 * "MiPass123" -> Válido
 * "corto" -> Inválido: Mínimo 8 caracteres, una mayúscula y un número
 */

public class Ejercicio70_ValidacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ValidacionStrategy e implementaciones

// TODO: Crear clase Formulario (Contexto)
