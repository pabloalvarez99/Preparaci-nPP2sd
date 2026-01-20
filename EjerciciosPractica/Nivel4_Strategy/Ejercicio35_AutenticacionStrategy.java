package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 35: STRATEGY DE AUTENTICACIÓN
 * ============================================
 *
 * OBJETIVO: Strategy para diferentes métodos de login.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Usuario con:
 *    - Atributos: id visita, username, email, telefono
 *    - passwordHash, otpSecret, huellaDactilar, tokenOAuth
 *
 * 2. Crear interface AutenticacionStrategy con:
 *    - boolean autenticar(Usuario usuario, String credencial)
 *    - String getNombre()
 *    - int getNivelSeguridad() // 1-5
 *    - boolean requiere2FA()
 *
 * 3. Crear implementaciones:
 *
 *    PasswordStrategy:
 *    - autenticar(): compara hash de credencial con passwordHash
 *    - getNivelSeguridad(): 2
 *    - requiere2FA(): false
 *
 *    OTPStrategy (One-Time Password):
 *    - autenticar(): valida código temporal
 *    - Simular generación de código 6 dígitos
 *    - getNivelSeguridad(): 4
 *    - requiere2FA(): true (es el 2FA)
 *
 *    BiometricoStrategy:
 *    - autenticar(): compara huella dactilar
 *    - getNivelSeguridad(): 5
 *    - requiere2FA(): false (es suficientemente seguro)
 *
 *    OAuthStrategy:
 *    - Atributo: proveedor ("Google", "Facebook", "GitHub")
 *    - autenticar(): valida token OAuth
 *    - getNivelSeguridad(): 3
 *    - requiere2FA(): depende de proveedor
 *
 *    TokenStrategy:
 *    - Para APIs y servicios
 *    - autenticar(): valida token JWT
 *    - getNivelSeguridad(): 3
 *
 *    DobleFactorStrategy:
 *    - Combina dos estrategias
 *    - Atributos: estrategiaPrimaria, estrategiaSecundaria
 *    - autenticar(): ambas deben pasar
 *    - getNivelSeguridad(): máximo de ambas + 1
 *
 * 4. Crear clase SistemaLogin con:
 *    - AutenticacionStrategy estrategiaActiva
 *    - ArrayList<Usuario> usuariosRegistrados
 *    - login(String username, String credencial): Usuario o null
 *    - cambiarMetodoAutenticacion(AutenticacionStrategy e)
 *    - getIntentosPermitidos(): basado en nivel seguridad
 *
 * 5. En el main:
 *    - Crear usuarios con diferentes credenciales
 *    - Probar login con cada estrategia
 *    - Simular intento fallido
 *    - Mostrar nivel de seguridad
 *
 * SALIDA ESPERADA:
 * === SISTEMA DE AUTENTICACIÓN ===
 *
 * Método actual: Password (Nivel seguridad: 2)
 *
 * Intentando login: usuario "juan123"
 * Credencial: ********
 * Verificando hash...
 * ✓ Login exitoso
 * Bienvenido, Juan Pérez
 *
 * ---
 *
 * Cambiando a: Autenticación Biométrica (Nivel: 5)
 *
 * Intentando login: usuario "maria456"
 * Escaneando huella dactilar...
 * Comparando patrones...
 * ✓ Login exitoso
 * Bienvenido, María García
 *
 * ---
 *
 * Cambiando a: Doble Factor (Password + OTP)
 * Nivel seguridad: 5
 *
 * Intentando login: usuario "admin"
 * Paso 1 - Password: ********
 * ✓ Password correcto
 * Paso 2 - Código OTP enviado a +52***789
 * Ingrese código: 847293
 * ✓ Código válido
 * ✓ Login exitoso
 *
 * ---
 *
 * Intento fallido:
 * Usuario: "hacker"
 * Password: ********
 * ✗ Credenciales inválidas
 * Intentos restantes: 2
 */

public class Ejercicio35_AutenticacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Usuario

// TODO: Crear interface AutenticacionStrategy

// TODO: Crear todas las estrategias de autenticación

// TODO: Crear clase SistemaLogin
