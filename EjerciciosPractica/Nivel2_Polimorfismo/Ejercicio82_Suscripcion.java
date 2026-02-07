package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 82: SUSCRIPCIONES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Lista polimórfica de suscripciones con precios y beneficios.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Suscripcion con:
 *    - id, nombreUsuario, activa (boolean)
 *    - Método abstracto double getPrecioMensual()
 *    - Método abstracto String getTipo()
 *    - Método abstracto String getBeneficios()
 *    - cancelar(): pone activa = false
 *
 * 2. Crear subclases:
 *    - Netflix: precio 5000, tipo "Streaming", beneficios "Series y películas"
 *    - Spotify: precio 2500, tipo "Música", beneficios "Sin anuncios, descarga"
 *    - Gym: precio 3500, tipo "Deportes", beneficios "Acceso ilimitado"
 *    - Diario: precio 1500, tipo "Noticias", beneficios "Edición digital"
 *    - Cloud: precio 4000, tipo "Almacenamiento", beneficios "100 GB"
 *
 * 3. Crear clase CuentaUsuario con:
 *    - ArrayList<Suscripcion> suscripciones
 *    - agregar(Suscripcion s)
 *    - getGastoMensualTotal(): suma getPrecioMensual() de activas
 *    - getPorTipo(String tipo): ArrayList de ese tipo
 *    - cancelarTodas(): cancela todas
 *    - listarActivas(): imprime solo activas
 *    - getSuscripcionMasCara(): la de mayor precio mensual
 *
 * 4. En el main:
 *    - Crear cuenta con 2 streaming, 1 música, 1 gym
 *    - Mostrar gasto mensual total
 *    - Listar activas
 *    - Mostrar la más cara
 *
 * SALIDA ESPERADA:
 * === SUSCRIPCIONES ACTIVAS ===
 * Netflix - $5000 - Series y películas
 * Spotify - $2500 - Sin anuncios, descarga
 * ...
 * Gasto mensual total: $11,000
 * Suscripción más cara: Netflix ($5000)
 */

public class Ejercicio82_Suscripcion {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Suscripcion y subclases

// TODO: Crear clase CuentaUsuario
