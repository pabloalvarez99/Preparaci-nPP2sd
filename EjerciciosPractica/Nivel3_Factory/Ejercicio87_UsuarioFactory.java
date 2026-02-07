package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 87: USUARIO FACTORY (DESDE LÍNEAS)
 * ============================================
 *
 * OBJETIVO: Factory que crea usuarios según rol desde archivo/líneas.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Usuario con:
 *    - id, nombre, email, activo (boolean)
 *    - Método abstracto String getRol()
 *    - Método abstracto String getPermisos()
 *    - Método abstracto boolean puedeAccederA(String recurso)
 *
 * 2. Crear subclases:
 *    - Admin: getRol() "Admin", permisos "Todos", puedeAccederA siempre true
 *    - Editor: getRol() "Editor", permisos "Crear, editar", puedeAccederA solo "posts", "media"
 *    - Lector: getRol() "Lector", permisos "Solo lectura", puedeAccederA solo "posts"
 *    - Invitado: getRol() "Invitado", permisos "Ninguno", puedeAccederA solo "public"
 *
 * 3. Crear UsuarioFactory con:
 *
 *    public static Usuario crearDesdeLinea(String linea)
 *
 *    Formato: "rol|id|nombre|email|activo"
 *    rol: ADMIN, EDITOR, LECTOR, INVITADO
 *    activo: true/false
 *
 *    public static ArrayList<Usuario> crearDesdeLineas(String[] lineas)
 *
 * 4. Crear clase SistemaUsuarios con:
 *    - ArrayList<Usuario> usuarios
 *    - cargarDesdeLineas(String[])
 *    - getPorRol(String rol): ArrayList
 *    - getActivos(): ArrayList
 *    - buscarPorEmail(String email): Usuario o null
 *    - contarPorRol(): imprimir cantidad por cada rol
 *
 * 5. En el main:
 *    - Cargar 6-8 usuarios desde array de líneas
 *    - Mostrar por rol
 *    - Verificar acceso: Admin a "config", Lector a "posts"
 *
 * SALIDA ESPERADA:
 * === USUARIOS CARGADOS ===
 * Total: 8 | Activos: 6
 * Por rol: Admin 1 | Editor 2 | Lector 4 | Invitado 1
 *
 * Admin puede acceder a config: true
 * Lector puede acceder a posts: true
 * Lector puede acceder a config: false
 */

public class Ejercicio87_UsuarioFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Usuario y subclases

// TODO: Crear UsuarioFactory

// TODO: Crear clase SistemaUsuarios
