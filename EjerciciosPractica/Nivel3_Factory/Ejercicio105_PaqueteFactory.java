package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 105: PAQUETE FACTORY (ENVÍOS)
 * ============================================
 *
 * OBJETIVO: Factory que crea paquetes según tipo de envío.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Paquete con:
 *    - id, destino, pesoKg, fragil (boolean)
 *    - Método abstracto double getCostoEnvio()
 *    - Método abstracto int getDiasEntrega()
 *    - Método abstracto String getTipoPaquete()
 *
 * 2. Crear subclases:
 *    - PaqueteEstandar: getCostoEnvio() = peso * 500, getDiasEntrega() 5
 *    - PaqueteExpress: getCostoEnvio() = peso * 1200, getDiasEntrega() 2
 *    - PaqueteFragil: getCostoEnvio() = peso * 800 + 2000 (extra), getDiasEntrega() 4
 *    - PaqueteInternacional: pais, getCostoEnvio() = peso * 2000 + 5000, getDiasEntrega() 15
 *    - PaqueteGrande: dimensiones (largo, ancho, alto), costo por volumen + peso
 *
 * 3. Crear PaqueteFactory:
 *    public static Paquete crearDesdeLinea(String linea)
 *    Formato: "tipo|id|destino|pesoKg|fragil|extras"
 *    tipo: ESTANDAR, EXPRESS, FRAGIL, INTERNACIONAL, GRANDE
 *
 * 4. Crear clase CentroDistribucion con:
 *    - ArrayList<Paquete> paquetes
 *    - recibirPaquete(Paquete p) o cargarDesdeLineas(String[])
 *    - getCostoTotalEnvios(): suma getCostoEnvio()
 *    - getPorTipo(String tipo): ArrayList
 *    - getFragiles(): ArrayList (solo fragil true)
 *    - getPromedioDiasEntrega(): promedio getDiasEntrega()
 *
 * 5. En el main:
 *    - Cargar 6-8 paquetes desde líneas
 *    - Mostrar costo total
 *    - Listar frágiles y promedio días
 *
 * SALIDA ESPERADA:
 * === CENTRO DE DISTRIBUCIÓN ===
 * Paquetes: 8
 * Costo total envíos: $45,200
 * Frágiles: 2
 * Promedio días entrega: 5.5
 */

public class Ejercicio105_PaqueteFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Paquete y subclases

// TODO: Crear PaqueteFactory y CentroDistribucion
