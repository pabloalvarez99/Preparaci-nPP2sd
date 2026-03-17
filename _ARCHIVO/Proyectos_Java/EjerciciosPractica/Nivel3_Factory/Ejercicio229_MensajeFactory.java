package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 229: FACTORY DE MENSAJES
 * ============================================
 *
 * OBJETIVO: Crear mensajes desde string "tipo|origen|destino|contenido".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Mensaje con:
 *    - id (auto), origen, destino, contenido
 *    - Método abstracto String getTipo()
 *    - Método abstracto int getPrioridad() (1-5)
 *
 * 2. Crear subclases:
 *    - MensajeEmail: asunto, prioridad 2
 *    - MensajeSMS: prioridad 3
 *    - MensajeUrgente: prioridad 1, vencimiento (String)
 *
 * 3. Crear MensajeFactory:
 *    - fromString(String linea): "EMAIL|a@b.com|b@c.com|Hola|Asunto"
 *    - Tipos: EMAIL, SMS, URGENTE
 *
 * 4. Crear Buzon con ArrayList<Mensaje>:
 *    - agregar(Mensaje m), cargarDesdeLineas(ArrayList<String>)
 *    - getPorTipo(String tipo)
 *    - getOrdenadosPorPrioridad()
 *
 * 5. En el main:
 *    - Cargar 2-3 mensajes desde strings
 *
 * SALIDA ESPERADA:
 * Buzón: 3 mensajes
 * Por prioridad: URGENTE, EMAIL, SMS
 */

public class Ejercicio229_MensajeFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Mensaje + subclases, MensajeFactory, Buzon
