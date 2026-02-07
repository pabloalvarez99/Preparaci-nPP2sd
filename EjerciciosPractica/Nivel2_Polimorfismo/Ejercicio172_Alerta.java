package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 172: ALERTAS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de alerta con prioridad y acción.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Alerta con:
 *    - String getMensaje()
 *    - int getPrioridad()
 *    - void ejecutarAccion()
 *    - String getTipoAlerta()
 *
 * 2. Crear implementaciones:
 *    - AlertaEmail: enviar email (simular imprimiendo)
 *    - AlertaSMS: enviar SMS
 *    - AlertaPush: notificación push
 *    - AlertaSonido: reproducir sonido (imprimir)
 *    - AlertaRegistro: escribir en log
 *
 * 3. Crear clase CentroAlertas con:
 *    - ArrayList<Alerta> cola
 *    - agregar(Alerta a)
 *    - procesarTodas(): ejecutarAccion() en cada una
 *    - getPorPrioridad(int p): ArrayList
 *    - getCriticas(): prioridad 1 o 2
 *    - ordenarPorPrioridad(): ordenar cola
 *
 * 4. En el main:
 *    - Centro con 2 email, 1 SMS, 1 push
 *    - Procesar todas
 *
 * SALIDA ESPERADA:
 * === PROCESANDO ALERTAS ===
 * [Email] Enviando: Sistema caído
 * [SMS] Enviando: Reinicio en 5 min
 * ...
 */

public class Ejercicio172_Alerta {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Alerta e implementaciones

// TODO: Crear clase CentroAlertas
