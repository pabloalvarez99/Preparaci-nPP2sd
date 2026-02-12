package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 208: NOTIFICACIONES (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes canales de notificación (email, SMS, push).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Notificacion con:
 *    - void enviar(String destinatario, String mensaje)
 *    - String getCanal()
 *    - boolean requiereConectividad()
 *
 * 2. Crear implementaciones:
 *    - EmailNotificacion: simular envío a "email@..."
 *    - SMSNotificacion: simular envío a "tel:..."
 *    - PushNotificacion: simular envío a "deviceId"
 *    - InAppNotificacion: solo guardar en lista (no envía fuera)
 *
 * 3. Crear clase Notificador con:
 *    - ArrayList<Notificacion> canales
 *    - agregarCanal(Notificacion n)
 *    - enviarATodos(String destinatario, String mensaje)
 *    - enviarPorCanal(String canal, String dest, String msg)
 *
 * 4. En el main:
 *    - Notificador con email y SMS, enviar "Alerta" a todos
 *
 * SALIDA ESPERADA:
 * [Email] Enviado a usuario@mail.com: Alerta
 * [SMS] Enviado a +54911...: Alerta
 */

public class Ejercicio208_Notificacion {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Notificacion e implementaciones

// TODO: Crear clase Notificador
