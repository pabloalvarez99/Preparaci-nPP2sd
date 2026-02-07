package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 76: SISTEMA CINE (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Sistema de un cine: películas, salas, entradas y reportes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Entrada con:
 *     - id, pelicula, sala, precioBase, horario
 *     - accept(EntradaVisitor v)
 *     - Método abstracto double getPrecioFinal()
 *     - Método abstracto String getTipoEntrada()
 *
 * 1.2 Subclases:
 *     EntradaGeneral: getPrecioFinal() = precioBase, tipo "General"
 *     Entrada3D: precioBase * 1.5, tipo "3D"
 *     EntradaVIP: precioBase * 2 + 500 (butaca preferencial), tipo "VIP"
 *     EntradaNinos: precioBase * 0.6 (menores 12), tipo "Niños"
 *     EntradaEstudiante: precioBase * 0.8, tipo "Estudiante"
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 EntradaFactory que crea desde línea:
 *     Formato: "tipo|pelicula|sala|precioBase|horario"
 *     tipo: GENERAL, 3D, VIP, NINOS, ESTUDIANTE
 *
 * 2.2 Método crearDesdeLinea(String linea): Entrada
 *     Método crearDesdeArchivo(String[] lineas): ArrayList<Entrada>
 *
 * ========================================
 * PARTE 3: STRATEGY (DESCUENTO)
 * ========================================
 *
 * 3.1 Interface DescuentoCineStrategy:
 *     - double aplicar(Entrada e)
 *     - String getNombre()
 *
 * 3.2 Implementaciones:
 *     SinDescuento: 0
 *     DescuentoMartes: 30% si horario contiene "Martes"
 *     DescuentoCombo: 15% si precioBase > 500
 *     DescuentoGrupo: 20% si se aplica a más de 4 entradas (usar en Sistema)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 EntradaVisitor con visit(EntradaGeneral), visit(Entrada3D), etc.
 *
 * 4.2 VisitorRecaudacionTotal: suma getPrecioFinal() de todas
 *
 * 4.3 VisitorConteoPorTipo: cuenta por getTipoEntrada()
 *
 * 4.4 VisitorEntradaMasCara: encuentra la de mayor getPrecioFinal()
 *
 * 4.5 VisitorReportePorSala: agrupa por sala y suma recaudación
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaCine:
 * - ArrayList<Entrada> entradas
 * - cargarDesdeLineas(String[] lineas) usando Factory
 * - setDescuento(DescuentoCineStrategy s)
 * - aplicarDescuento() a cada entrada (o al total según enunciado)
 * - ejecutarVisitor(EntradaVisitor v)
 * - getResumen(): recaudación total, cantidad por tipo
 *
 * App: main que crea líneas de ejemplo, carga, aplica visitor y muestra resumen.
 *
 * SALIDA ESPERADA:
 * === CINE - REPORTE ===
 * Entradas cargadas: 12
 * Recaudación total: $8,450.00
 * Por tipo: General 5 | 3D 3 | VIP 2 | Niños 1 | Estudiante 1
 * Entrada más cara: VIP - Avatar (Sala 1) - $1,500.00
 * Por sala: Sala 1: $3,200 | Sala 2: $2,800 | Sala 3: $2,450
 */

public class Ejercicio76_Cine {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Entrada + subclases
// TODO: EntradaFactory
// TODO: DescuentoCineStrategy + implementaciones
// TODO: EntradaVisitor + visitors concretos
// TODO: SistemaCine y App
