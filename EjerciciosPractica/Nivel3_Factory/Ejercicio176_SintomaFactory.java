package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 176: SÍNTOMA FACTORY (SALUD)
 * ============================================
 *
 * OBJETIVO: Factory que crea síntomas/registros desde línea.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta RegistroSalud con:
 *    - id, fecha, intensidad (1-10)
 *    - Método abstracto String getCategoria()
 *    - Método abstracto String getRecomendacion()
 *
 * 2. Crear subclases:
 *    - SintomaDolor: zona, getCategoria() "Dolor"
 *    - SintomaFiebre: temperatura, getCategoria() "Fiebre"
 *    - SintomaPresion: sistolica, diastolica, getCategoria() "Presión"
 *    - SintomaSueño: horas, getCategoria() "Sueño"
 *
 * 3. Crear SintomaFactory:
 *    public static RegistroSalud crearDesdeLinea(String linea)
 *    Formato: "tipo|id|fecha|intensidad|extras"
 *
 * 4. Crear clase HistorialSalud con:
 *    - ArrayList<RegistroSalud> registros
 *    - cargarDesdeLineas(String[])
 *    - getPorCategoria(String cat): ArrayList
 *    - getRegistrosIntensos(int umbral): intensidad >= umbral
 *
 * 5. En el main:
 *    - Cargar 5-6 registros
 *
 * SALIDA ESPERADA:
 * === HISTORIAL ===
 * Registros: 6
 * Por categoría: Dolor 2 | Fiebre 1 | Presión 2 | Sueño 1
 */

public class Ejercicio176_SintomaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta RegistroSalud y subclases

// TODO: Crear SintomaFactory y HistorialSalud
