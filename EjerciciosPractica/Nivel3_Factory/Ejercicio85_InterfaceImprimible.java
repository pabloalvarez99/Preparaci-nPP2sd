package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 85: INTERFACE IMPRIMIBLE
 * ============================================
 *
 * OBJETIVO: Interface como contrato para objetos que se pueden imprimir.
 *
 * INSTRUCCIONES:
 * 1. Crear interface Imprimible con:
 *    - String getContenidoParaImpresion()
 *    - int getNumeroPaginas()
 *    - String getTipoDocumento()
 *    - boolean requiereColor()
 *
 * 2. Crear clases que implementan Imprimible:
 *
 *    Factura: numero, cliente, items (String), total
 *    - getContenidoParaImpresion(): cabecera + items + total
 *    - getNumeroPaginas(): 1
 *    - getTipoDocumento(): "Factura"
 *    - requiereColor(): false
 *
 *    Informe: titulo, secciones (ArrayList<String>), graficos (boolean)
 *    - getNumeroPaginas(): según cantidad de secciones (1 por cada 2 secciones)
 *    - requiereColor(): valor de graficos
 *
 *    Foto: titulo, resolucion (String), formato (JPG/PNG)
 *    - getNumeroPaginas(): 1
 *    - getTipoDocumento(): "Foto"
 *    - requiereColor(): true
 *
 *    Contrato: partes (String), clausulas (int), firmado (boolean)
 *    - getNumeroPaginas(): clausulas / 5 + 1
 *    - requiereColor(): false
 *
 * 3. Crear clase ColaImpresion con:
 *    - ArrayList<Imprimible> cola
 *    - agregar(Imprimible i)
 *    - getTotalPaginas(): suma de getNumeroPaginas()
 *    - getDocumentosQueRequierenColor(): ArrayList
 *    - imprimirTodos(): imprime getContenidoParaImpresion() de cada uno
 *    - getPorTipo(String tipo): filtra por getTipoDocumento()
 *
 * 4. En el main:
 *    - Crear cola con 1 factura, 1 informe, 2 fotos
 *    - Mostrar total páginas
 *    - Listar los que requieren color
 *
 * SALIDA ESPERADA:
 * === COLA DE IMPRESIÓN ===
 * Total documentos: 4 | Total páginas: 8
 * Requieren color: 3 (Informe con gráficos, Foto x2)
 *
 * Imprimiendo...
 * --- Factura #001 ---
 * Cliente: Juan Pérez...
 */

public class Ejercicio85_InterfaceImprimible {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface Imprimible e implementaciones

// TODO: Crear clase ColaImpresion
