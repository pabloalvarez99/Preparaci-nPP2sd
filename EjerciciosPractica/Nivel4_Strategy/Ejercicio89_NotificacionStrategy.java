package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 89: STRATEGY DE NOTIFICACIÓN
 * ============================================
 *
 * OBJETIVO: Strategy para enviar notificaciones por distintos canales.
 *
 * INSTRUCCIONES:
 * 1. Crear interface NotificacionStrategy con:
 *    - void enviar(String destinatario, String asunto, String mensaje)
 *    - String getCanal()
 *    - int getCostoEnvio() // en pesos (simulado)
 *    - boolean requiereConfirmacion()
 *
 * 2. Crear implementaciones:
 *
 *    EmailStrategy:
 *    - enviar: imprime "Enviando email a [destinatario]: [asunto]"
 *    - getCanal(): "Email"
 *    - getCostoEnvio(): 0
 *    - requiereConfirmacion(): false
 *
 *    SMSStrategy:
 *    - enviar: imprime "SMS a [destinatario]: [mensaje] (max 160 chars)"
 *    - getCanal(): "SMS"
 *    - getCostoEnvio(): 5
 *    - requiereConfirmacion(): true
 *
 *    PushStrategy:
 *    - enviar: imprime "Push a dispositivo [destinatario]"
 *    - getCanal(): "Push"
 *    - getCostoEnvio(): 0
 *    - requiereConfirmacion(): false
 *
 *    WhatsAppStrategy:
 *    - enviar: imprime "WhatsApp a [destinatario]"
 *    - getCanal(): "WhatsApp"
 *    - getCostoEnvio(): 2
 *    - requiereConfirmacion(): true
 *
 * 3. Crear clase Notificador (Contexto):
 *    - NotificacionStrategy estrategia
 *    - setCanal(NotificacionStrategy s)
 *    - notificar(String dest, String asunto, String msg): delega
 *    - getCostoUltimoEnvio(): int (guardar último costo)
 *
 * 4. En el main:
 *    - Crear Notificador
 *    - Enviar misma notificación por Email, SMS y WhatsApp
 *    - Mostrar costo por canal
 *
 * SALIDA ESPERADA:
 * === NOTIFICACIONES ===
 * Canal: Email - Enviando email a user@mail.com: Recordatorio
 * Costo: $0
 *
 * Canal: SMS - SMS a +56912345678: Tu cita es mañana (max 160 chars)
 * Costo: $5
 *
 * Canal: WhatsApp - WhatsApp a +56912345678
 * Costo: $2
 */

public class Ejercicio89_NotificacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface NotificacionStrategy e implementaciones

// TODO: Crear clase Notificador (Contexto)
