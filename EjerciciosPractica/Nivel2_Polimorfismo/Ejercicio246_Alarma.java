package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 246: ALARMAS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de alarma (sonido, visual, notificación).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Alarma con:
 *    - void activar(String mensaje)
 *    - void desactivar()
 *    - String getTipo()
 *    - boolean isActiva()
 *
 * 2. Crear implementaciones:
 *    - AlarmaSonido: simular "BEEP: mensaje"
 *    - AlarmaVisual: simular "LUZ: mensaje"
 *    - AlarmaNotificacion: simular "NOTIF: mensaje"
 *
 * 3. Crear clase SistemaAlarmas con:
 *    - ArrayList<Alarma> alarmas
 *    - agregar(Alarma a), quitar(String tipo)
 *    - activarTodas(String mensaje)
 *    - desactivarTodas()
 *
 * 4. En el main:
 *    - Sistema con sonido y visual, activar "Incendio"
 *
 * SALIDA ESPERADA:
 * [Sonido] BEEP: Incendio
 * [Visual] LUZ: Incendio
 */

public class Ejercicio246_Alarma {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Alarma e implementaciones

// TODO: Crear clase SistemaAlarmas
