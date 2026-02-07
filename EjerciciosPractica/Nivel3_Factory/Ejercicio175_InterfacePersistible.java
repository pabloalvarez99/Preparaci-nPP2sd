package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 175: INTERFACE PERSISTIBLE
 * ============================================
 *
 * OBJETIVO: Interface para entidades que se pueden guardar/cargar (simulado).
 *
 * INSTRUCCIONES:
 * 1. Crear interface Persistible con:
 *    - String toLinea()
 *    - void desdeLinea(String linea)
 *    - String getId()
 *    - String getTipoEntidad()
 *
 * 2. Crear clases que implementan Persistible:
 *    - Configuracion: clave, valor; toLinea() "clave=valor"
 *    - UsuarioPersist: id, nombre, email; toLinea() "id|nombre|email"
 *    - ProductoPersist: id, nombre, precio; toLinea() "id|nombre|precio"
 *
 * 3. Crear clase Repositorio con:
 *    - ArrayList<Persistible> entidades
 *    - agregar(Persistible p)
 *    - guardarTodo(): imprime toLinea() de cada uno (simular archivo)
 *    - cargarDesdeLineas(String[] lineas, String tipo): crea instancias según tipo y desdeLinea
 *    - getPorTipo(String tipo): ArrayList
 *
 * 4. En el main:
 *    - Agregar 2 configs, 1 usuario
 *    - guardarTodo (imprimir líneas)
 *
 * SALIDA ESPERADA:
 * === GUARDAR ===
 * config=valor
 * usuario|1|Juan|juan@mail.com
 */

public class Ejercicio175_InterfacePersistible {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Persistible e implementaciones

// TODO: Crear clase Repositorio
