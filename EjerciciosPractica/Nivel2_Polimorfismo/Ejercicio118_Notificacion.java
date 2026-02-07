package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 118: NOTIFICACIONES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes canales de notificación con prioridad.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Notificacion con:
 *    - void enviar(String destinatario, String mensaje)
 *    - String getCanal()
 *    - int getPrioridadMaxima() // 1-5
 *    - boolean soportaUrgente()
 *
 * 2. Crear implementaciones:
 *    - EmailNotificacion: getCanal() "Email", prioridad 3
 *    - SMSNotificacion: getCanal() "SMS", prioridad 5, soportaUrgente true
 *    - PushNotificacion: getCanal() "Push", prioridad 4
 *    - SlackNotificacion: getCanal() "Slack", prioridad 2
 *
 * 3. Crear clase CentroNotificaciones con:
 *    - ArrayList<Notificacion> canales
 *    - agregarCanal(Notificacion n)
 *    - notificarATodos(String dest, String msg): envía por cada canal
 *    - notificarUrgente(String dest, String msg): solo canales con soportaUrgente()
 *    - getCanalesPorPrioridad(): ordenados por getPrioridadMaxima() desc
 *    - getCanal(String nombre): busca por getCanal()
 *
 * 4. En el main:
 *    - Crear centro con Email, SMS, Push
 *    - Notificar a todos y solo urgente
 *
 * SALIDA ESPERADA:
 * === NOTIFICACIÓN A TODOS ===
 * [Email] Enviando a user@mail.com: Alerta sistema
 * [SMS] Enviando a +569...: Alerta sistema
 * [Push] Enviando a device-1: Alerta sistema
 *
 * === URGENTE (SMS) ===
 * [SMS] URGENTE: Alerta sistema
 */

public class Ejercicio118_Notificacion {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Notificacion e implementaciones

// TODO: Crear clase CentroNotificaciones
