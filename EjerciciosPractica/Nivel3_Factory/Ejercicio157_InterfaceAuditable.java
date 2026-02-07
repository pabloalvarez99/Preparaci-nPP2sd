package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 157: INTERFACE AUDITABLE
 * ============================================
 *
 * OBJETIVO: Interface para entidades que se pueden auditar.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Auditable con:
 *    - String getAuditoriaResumen()
 *    - String getUsuarioModificacion()
 *    - long getFechaUltimaModificacion()
 *    - String getEntidadTipo()
 *
 * 2. Crear clases que implementan Auditable:
 *    - UsuarioAudit: id, nombre, ultimaModificacion, usuarioMod
 *    - PedidoAudit: numero, estado, fechaMod, usuarioMod
 *    - ConfigAudit: clave, valor, fechaMod
 *
 * 3. Crear clase LogAuditoria con:
 *    - ArrayList<Auditable> registros
 *    - agregar(Auditable a)
 *    - getPorTipo(String tipo): ArrayList
 *    - getModificadosPor(String usuario): ArrayList
 *    - listarResumen(): imprime getAuditoriaResumen() de cada uno
 *
 * 4. En el main:
 *    - Log con 2 usuarios, 1 pedido
 *
 * SALIDA ESPERADA:
 * === LOG AUDITORÍA ===
 * [Usuario] id=1 - Modificado por admin
 * [Pedido] #101 - Modificado por ventas
 */

public class Ejercicio157_InterfaceAuditable {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Auditable e implementaciones

// TODO: Crear clase LogAuditoria
