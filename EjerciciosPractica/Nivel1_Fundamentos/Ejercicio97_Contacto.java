package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 97: CLASE CONTACTO (AGENDA)
 * ============================================
 *
 * OBJETIVO: Encapsulación, validación y métodos de dominio.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Contacto con atributos PRIVADOS:
 *    - nombre (String)
 *    - telefono (String)
 *    - email (String)
 *    - favorito (boolean)
 *
 * 2. Implementar:
 *    - Constructor(nombre, telefono, email)
 *    - Validar: teléfono solo dígitos y/o +, mínimo 8; email debe contener @
 *    - Getters y setters (setters que validen)
 *    - marcarFavorito() / desmarcarFavorito()
 *    - tieneEmail(): true si email no es null ni vacío
 *    - getIniciales(): primeras letras de cada palabra del nombre (ej. "Juan Pérez" -> "JP")
 *    - coincideBusqueda(String texto): true si nombre, teléfono o email contienen el texto (ignore case)
 *    - toString(): nombre, teléfono, email y ★ si favorito
 *
 * 3. En el main:
 *    - Crear 4 contactos (2 con email, 2 favoritos)
 *    - Buscar "Juan" y mostrar coincidencias
 *    - Mostrar iniciales de cada uno
 *
 * SALIDA ESPERADA:
 * Contacto: Juan Pérez - +56912345678 - juan@mail.com ★
 * Iniciales: JP
 * Búsqueda "maria": 1 resultado - María García
 */

public class Ejercicio97_Contacto {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Contacto
