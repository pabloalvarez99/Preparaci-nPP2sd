package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 211: FACTORY DE CONFIGURACIÓN
 * ============================================
 *
 * OBJETIVO: Crear objetos de configuración desde texto (clave=valor, secciones).
 *
 * INSTRUCCIONES:
 * 1. Crear interface ConfigItem con:
 *    - String getClave(), String getValor()
 *    - void setValor(String v)
 *
 * 2. Crear clase ConfigParametro que implementa ConfigItem:
 *    - clave, valor (String)
 *
 * 3. Crear clase ConfigSeccion con:
 *    - nombre (String), ArrayList<ConfigItem> items
 *    - agregar(ConfigItem i), get(String clave)
 *
 * 4. Crear ConfigFactory con método estático:
 *    - ConfigSeccion fromString(String texto)
 *    - Formato: [seccion]\nclave=valor\nclave2=valor2
 *    - Puede haber varias secciones
 *
 * 5. En el main:
 *    - Parsear "[db]\nhost=localhost\nport=5432"
 *
 * SALIDA ESPERADA:
 * Sección: db
 *   host = localhost
 *   port = 5432
 */

public class Ejercicio211_ConfigFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ConfigItem, ConfigParametro, ConfigSeccion

// TODO: Crear ConfigFactory
