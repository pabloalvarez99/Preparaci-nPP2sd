package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 226: PLUGINS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Diferentes plugins que se ejecutan en un host.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Plugin con:
 *    - void ejecutar(String entrada)
 *    - String getNombre()
 *    - String getVersion()
 *    - boolean requierePermisos()
 *
 * 2. Crear implementaciones:
 *    - PluginTraductor: simula traducir entrada a inglés
 *    - PluginResumen: simula resumir (primeros 50 caracteres)
 *    - PluginValidacion: simula validar (no vacío, longitud)
 *
 * 3. Crear clase Host con:
 *    - ArrayList<Plugin> plugins
 *    - registrar(Plugin p), desregistrar(String nombre)
 *    - ejecutarTodos(String entrada)
 *    - ejecutar(String nombrePlugin, String entrada)
 *    - listarPlugins(): nombres y versiones
 *
 * 4. En el main:
 *    - Host con 2 plugins, ejecutar todos con "Hola mundo"
 *
 * SALIDA ESPERADA:
 * [Traductor] Ejecutando: Hola mundo -> Hello world
 * [Resumen] Ejecutando: Hola mundo -> Hola mundo (10 chars)
 */

public class Ejercicio226_Plugin {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Plugin e implementaciones

// TODO: Crear clase Host
