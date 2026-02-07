package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 154: MEDICAMENTOS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes tipos de medicamento con dosis y vía de administración.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Medicamento con:
 *    - nombre, principioActivo, requiereReceta (boolean)
 *    - Método abstracto String getViaAdministracion()
 *    - Método abstracto String getFormaFarmaceutica()
 *    - Método abstracto double getPrecioUnitario()
 *
 * 2. Crear subclases:
 *    - Tableta: mgPorUnidad, cantidad, getFormaFarmaceutica() "Tableta"
 *    - Jarabe: mlPorFrasco, getFormaFarmaceutica() "Jarabe"
 *    - Inyectable: getViaAdministracion() "Inyectable"
 *    - Topico: areaUso, getFormaFarmaceutica() "Crema/Gel"
 *
 * 3. Crear clase Botiquin con:
 *    - ArrayList<Medicamento> medicamentos
 *    - agregar(Medicamento m)
 *    - getConReceta(): ArrayList
 *    - getPorVia(String via): ArrayList
 *    - getValorTotal(): suma getPrecioUnitario()
 *    - getMasCaro(): mayor getPrecioUnitario()
 *
 * 4. En el main:
 *    - Botiquín con 2 tabletas, 1 jarabe, 1 tópico
 *
 * SALIDA ESPERADA:
 * === BOTIQUÍN ===
 * Medicamentos: 4
 * Valor total: $25,000
 * Con receta: 1
 * Más caro: Jarabe X ( $8,000)
 */

public class Ejercicio154_Medicamento {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Medicamento y subclases

// TODO: Crear clase Botiquin
