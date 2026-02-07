package Nivel4_Strategy;

/**
 * ============================================
 * EJERCICIO 88: STRATEGY DE SERIALIZACIÓN
 * ============================================
 *
 * OBJETIVO: Strategy para guardar/cargar datos en distintos formatos.
 *
 * INSTRUCCIONES:
 * 1. Crear interface SerializacionStrategy con:
 *    - String serializar(Object datos)
 *    - Object deserializar(String texto)
 *    - String getFormato()
 *    - String getExtension()
 *
 * 2. Crear implementaciones (simuladas con datos simples):
 *
 *    JSONStrategy (simulado):
 *    - serializar: retorna string tipo "{\"nombre\":\"X\",\"valor\":1}"
 *    - getFormato(): "JSON"
 *    - getExtension(): ".json"
 *
 *    XMLStrategy (simulado):
 *    - serializar: retorna "<datos><nombre>X</nombre><valor>1</valor></datos>"
 *    - getFormato(): "XML"
 *    - getExtension(): ".xml"
 *
 *    CSVStrategy:
 *    - serializar: "nombre,valor\nX,1"
 *    - getFormato(): "CSV"
 *    - getExtension(): ".csv"
 *
 *    PropiedadesStrategy:
 *    - serializar: "nombre=X\nvalor=1"
 *    - getFormato(): "Properties"
 *    - getExtension(): ".properties"
 *
 * 3. Crear clase Persistencia (Contexto):
 *    - SerializacionStrategy estrategia
 *    - setFormato(SerializacionStrategy s)
 *    - guardar(String ruta, Object datos): concatena ruta + extension, "guarda" (imprime)
 *    - String serializar(Object datos): delega
 *
 * 4. En el main:
 *    - Crear objeto simple (ej. Map o clase con nombre, valor)
 *    - Probar cada estrategia: serializar e imprimir resultado
 *    - Cambiar formato y guardar con distinta extensión
 *
 * SALIDA ESPERADA:
 * === SERIALIZACIÓN ===
 * Formato: JSON
 * {"nombre":"Config","valor":100}
 *
 * Cambiando a XML...
 * <datos><nombre>Config</nombre><valor>100</valor></datos>
 *
 * Guardando como config.properties
 * nombre=Config
 * valor=100
 */

public class Ejercicio88_SerializacionStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface SerializacionStrategy e implementaciones

// TODO: Crear clase Persistencia (Contexto)
