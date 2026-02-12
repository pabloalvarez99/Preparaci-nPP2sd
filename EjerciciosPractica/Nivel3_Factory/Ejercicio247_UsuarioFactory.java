package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 247: FACTORY DE USUARIOS
 * ============================================
 *
 * OBJETIVO: Crear usuarios desde string "tipo|id|nombre|email|extra".
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Usuario con:
 *    - id, nombre, email
 *    - Método abstracto String getRol()
 *    - Método abstracto boolean puedeModificar()
 *
 * 2. Crear subclases:
 *    - Admin: puedeModificar true
 *    - Editor: puedeModificar true
 *    - Lector: puedeModificar false
 *
 * 3. Crear UsuarioFactory:
 *    - fromString(String linea): "ADMIN|1|Juan|j@mail.com"
 *    - Tipos: ADMIN, EDITOR, LECTOR
 *
 * 4. Crear RepositorioUsuarios con ArrayList<Usuario>:
 *    - agregar(Usuario u), cargarDesdeLineas(ArrayList<String>)
 *    - getPorRol(String rol)
 *    - getModificadores(): los que pueden modificar
 *
 * 5. En el main:
 *    - Cargar admin, editor, lector
 *
 * SALIDA ESPERADA:
 * Usuarios: 3
 * Pueden modificar: 2 (Admin, Editor)
 */

public class Ejercicio247_UsuarioFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear Usuario + subclases, UsuarioFactory, RepositorioUsuarios
