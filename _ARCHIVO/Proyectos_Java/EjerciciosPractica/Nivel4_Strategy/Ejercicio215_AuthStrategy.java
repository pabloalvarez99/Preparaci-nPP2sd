package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 215: STRATEGY DE AUTENTICACIÓN
 * ============================================
 *
 * OBJETIVO: Diferentes métodos de autenticación (password, token, biometrico simulado).
 *
 * INSTRUCCIONES:
 * 1. Crear interface AuthStrategy con:
 *    - boolean autenticar(String usuario, String credencial)
 *    - String getMetodo()
 *
 * 2. Crear implementaciones:
 *    - PasswordAuth: credencial == "password123" (o comparar con almacén simulado)
 *    - TokenAuth: credencial empieza con "token_"
 *    - BiometricoAuth: credencial == "biometric_ok" (simulado)
 *
 * 3. Crear clase Autenticador (Contexto):
 *    - AuthStrategy estrategia
 *    - setEstrategia(AuthStrategy s)
 *    - boolean login(String usuario, String credencial)
 *    - Mostrar mensaje según éxito/fallo
 *
 * 4. En el main:
 *    - Probar con password y con token
 *
 * SALIDA ESPERADA:
 * [Password] Usuario 'admin' autenticado: true
 * [Token] Usuario 'admin' autenticado: true
 */

public class Ejercicio215_AuthStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface AuthStrategy e implementaciones

// TODO: Crear clase Autenticador (Contexto)
