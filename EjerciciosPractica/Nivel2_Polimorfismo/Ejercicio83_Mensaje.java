package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 83: MENSAJES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de mensaje con formato y prioridad.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Mensaje con:
 *    - String getContenido()
 *    - String getRemitente()
 *    - int getPrioridad() // 1=baja, 2=media, 3=alta, 4=urgente
 *    - String getFormatoEnvio() // cómo se envía
 *    - String getPrefijo() // "[EMAIL]", "[SMS]", etc.
 *
 * 2. Crear implementaciones:
 *    - Email: contenido, remitente, asunto, prioridad
 *      getFormatoEnvio(): "Correo electrónico", getPrefijo(): "[EMAIL]"
 *
 *    - SMS: contenido, remitente (número), prioridad
 *      getFormatoEnvio(): "Texto corto", getPrefijo(): "[SMS]"
 *
 *    - Push: contenido, remitente (app), prioridad
 *      getFormatoEnvio(): "Notificación push", getPrefijo(): "[PUSH]"
 *
 *    - WhatsApp: contenido, remitente, prioridad
 *      getFormatoEnvio(): "WhatsApp", getPrefijo(): "[WA]"
 *
 * 3. Crear clase Bandeja con:
 *    - ArrayList<Mensaje> mensajes
 *    - agregar(Mensaje m)
 *    - getMensajesPrioridadAlta(): prioridad >= 3
 *    - getPorPrefijo(String prefijo): filtra por getPrefijo()
 *    - getCantidadTotal(): int
 *    - listarTodos(): imprime cada uno con prefijo + contenido
 *    - getMensajeMasLargo(): el de getContenido() más largo
 *
 * 4. En el main:
 *    - Crear bandeja con 2 emails, 1 SMS, 2 WhatsApp
 *    - Listar todos
 *    - Mostrar solo prioridad alta
 *    - Mensaje más largo
 *
 * SALIDA ESPERADA:
 * === BANDEJA ===
 * [EMAIL] Asunto: Reunión - Hola, confirmamos reunión...
 * [SMS] Llego en 5 min
 * [WA] ¿Traes el informe?
 * ...
 * Prioridad alta: 2 mensajes
 * Mensaje más largo: [EMAIL] ... (150 caracteres)
 */

public class Ejercicio83_Mensaje {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Mensaje e implementaciones

// TODO: Crear clase Bandeja
