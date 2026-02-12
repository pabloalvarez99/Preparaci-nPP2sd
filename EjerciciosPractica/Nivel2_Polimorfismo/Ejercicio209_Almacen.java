package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 209: ALMACÉN (POLIMORFISMO - ÍTEMS)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de ítems en un almacén (perecedero, frágil, estándar).
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Item con:
 *    - id, nombre, peso, precioBase
 *    - Método abstracto double getPrecioEnvio()
 *    - Método abstracto String getTipoItem()
 *    - Método abstracto boolean requiereCuidadoEspecial()
 *
 * 2. Crear subclases:
 *    - ItemEstandar: envío = precioBase * 0.05
 *    - ItemPerecedero: envío = precioBase * 0.10, requiere refrigeración
 *    - ItemFragil: envío = precioBase * 0.15, requiere embalaje especial
 *
 * 3. Crear clase Almacen con:
 *    - ArrayList<Item> items
 *    - agregar(Item i), eliminar(String id)
 *    - getCostoTotalEnvio()
 *    - getItemsQueRequierenCuidado(): lista filtrada
 *    - getCantidadPorTipo(): mapa o resumen por tipo
 *
 * 4. En el main:
 *    - Almacén con 2 estándar, 1 perecedero, 1 frágil
 *
 * SALIDA ESPERADA:
 * Almacén: 4 ítems | Costo envío total: $X
 * Con cuidado especial: 2 ítems
 */

public class Ejercicio209_Almacen {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Item y subclases

// TODO: Crear clase Almacen
