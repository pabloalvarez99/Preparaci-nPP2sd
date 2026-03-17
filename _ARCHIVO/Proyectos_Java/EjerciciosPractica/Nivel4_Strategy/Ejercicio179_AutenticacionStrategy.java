package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 179: STRATEGY DE AUTENTICACIÓN (EXTENDIDO)
 * ============================================
 *
 * OBJETIVO: Strategy para distintos métodos de login (simulados).
 *
 * INSTRUCCIONES:
 * 1. Crear interface AutenticacionStrategy con:
 *    - boolean autenticar(String usuario, String credencial)
 *    - String getMetodo()
 *    - boolean requiereSegundoFactor()
 *
 * 2. Crear implementaciones (simuladas, usuario/credencial fijos o en mapa):
 *    - PasswordStrategy: credencial == password guardado
 *    - PinStrategy: credencial 4-6 dígitos
 *    - TokenStrategy: credencial == código temporal
 *    - BiometricoStrategy: simular siempre true
 *    - SSOStrategy: simular con "sso:token"
 *
 * 3. Crear clase LoginService (Contexto):
 *    - AutenticacionStrategy estrategia
 *    - setMetodo(AutenticacionStrategy s)
 *    - boolean login(String usuario, String credencial)
 *
 * 4. En el main:
 *    - Probar con password y con PIN
 *
 * SALIDA ESPERADA:
 * Método: Password - Login: true
 * Método: PIN - Login: false (PIN incorrecto)
 */

public class Ejercicio179_AutenticacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface AutenticacionStrategy e implementaciones

// TODO: Crear clase LoginService (Contexto)
