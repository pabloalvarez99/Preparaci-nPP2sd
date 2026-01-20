package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 15: SISTEMA DE NOTIFICACIONES
 * ============================================
 *
 * OBJETIVO: Practicar polimorfismo con múltiples implementaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Notificacion con:
 *    - Atributos: destinatario, mensaje, fechaCreacion
 *    - Constructor
 *    - Método abstracto enviar(): boolean
 *    - Método abstracto getCosto(): double
 *    - Método abstracto getTipo(): String
 *    - toString()
 *
 * 2. Crear subclases:
 *
 *    NotificacionEmail:
 *    - Atributo adicional: asunto, adjuntos (int)
 *    - enviar(): imprime "Enviando email a [destinatario]..." y retorna true
 *    - getCosto(): 0.01 por email + 0.05 por adjunto
 *    - getTipo(): "EMAIL"
 *
 *    NotificacionSMS:
 *    - Atributo adicional: numeroTelefono
 *    - enviar(): imprime "Enviando SMS a [numero]..."
 *      * Retorna false si mensaje > 160 caracteres
 *    - getCosto(): 0.10 por SMS
 *    - getTipo(): "SMS"
 *
 *    NotificacionPush:
 *    - Atributo adicional: appId, prioridad (1-5)
 *    - enviar(): imprime "Enviando push a dispositivo..."
 *    - getCosto(): 0.001 (casi gratis)
 *    - getTipo(): "PUSH"
 *
 *    NotificacionWhatsApp:
 *    - Atributo adicional: numeroWhatsApp, incluyeImagen (boolean)
 *    - enviar(): imprime "Enviando WhatsApp..."
 *    - getCosto(): 0.05 base + 0.10 si incluye imagen
 *    - getTipo(): "WHATSAPP"
 *
 * 3. Crear clase SistemaNotificaciones con:
 *    - ArrayList<Notificacion> historial
 *    - enviarNotificacion(Notificacion n): envía y agrega al historial
 *    - enviarATodos(String mensaje, ArrayList<String> destinatarios, String tipo):
 *      * Crea y envía notificación del tipo especificado a cada destinatario
 *    - getCostoTotal(): suma de costos del historial
 *    - getEstadisticas(): cuenta por tipo
 *    - getNotificacionesFallidas(): ArrayList con las que retornaron false
 *
 * 4. En el main:
 *    - Crear sistema de notificaciones
 *    - Enviar: 3 emails, 2 SMS (uno muy largo que falle), 4 push, 2 WhatsApp
 *    - Mostrar costo total
 *    - Mostrar estadísticas
 *    - Mostrar notificaciones fallidas
 *
 * SALIDA ESPERADA:
 * === ENVIANDO NOTIFICACIONES ===
 * Enviando email a juan@email.com... OK
 * Enviando email a maria@email.com... OK
 * Enviando email a pedro@email.com... OK
 * Enviando SMS a +123456789... OK
 * Enviando SMS a +987654321... FALLIDO (mensaje muy largo)
 * Enviando push a dispositivo... OK
 * (etc.)
 *
 * === RESUMEN ===
 * Total enviadas: 11
 * Exitosas: 10
 * Fallidas: 1
 *
 * Costo total: $0.47
 *
 * Por tipo:
 * - EMAIL: 3 ($0.03)
 * - SMS: 2 ($0.20)
 * - PUSH: 4 ($0.004)
 * - WHATSAPP: 2 ($0.15)
 *
 * Notificaciones fallidas:
 * - SMS a +987654321: mensaje excede 160 caracteres
 */

public class Ejercicio15_Notificaciones {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Notificacion

// TODO: Crear NotificacionEmail, NotificacionSMS, NotificacionPush, NotificacionWhatsApp

// TODO: Crear clase SistemaNotificaciones
