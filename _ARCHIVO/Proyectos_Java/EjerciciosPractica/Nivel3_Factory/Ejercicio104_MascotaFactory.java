package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 104: MASCOTA FACTORY
 * ============================================
 *
 * OBJETIVO: Factory que crea mascotas desde código o línea.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Mascota con:
 *    - id, nombre, edad, dueño
 *    - Método abstracto String getEspecie()
 *    - Método abstracto String getSonido()
 *    - Método abstracto double getCostoMensual()
 *
 * 2. Crear subclases:
 *    - Perro: raza, tamaño (pequeño/mediano/grande), costo según tamaño
 *    - Gato: indoor (boolean), costo fijo 15000
 *    - Hamster: tipoJaula, costo 5000
 *    - Pajaro: especie (canario/loro), costo 8000
 *    - Pez: tipoAcuario, cantidad, costo 3000 + 500 por pez
 *
 * 3. Crear MascotaFactory con:
 *    public static Mascota crear(String codigo, String nombre, int edad, String dueno, String... extras)
 *    Códigos: "PERRO", "GATO", "HAMSTER", "PAJARO", "PEZ"
 *
 *    public static Mascota crearDesdeLinea(String linea)
 *    Formato: "codigo|id|nombre|edad|dueno|extras..."
 *
 * 4. En el main:
 *    - Crear 5 mascotas con factory (una de cada tipo)
 *    - Crear desde 2-3 líneas
 *    - Mostrar costo mensual total de todas
 *
 * SALIDA ESPERADA:
 * === MASCOTAS ===
 * Perro Max (Labrador, grande) - $25,000/mes
 * Gato Luna (indoor) - $15,000/mes
 * ...
 * Costo mensual total: $68,500
 */

public class Ejercicio104_MascotaFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Mascota y subclases

// TODO: Crear MascotaFactory
