package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 94: SISTEMA STREAMING (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Plataforma de streaming: contenido, usuarios y reproducciones.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Contenido con:
 *     - id, titulo, duracionMinutos, anio, genero
 *     - accept(ContenidoVisitor v)
 *     - Método abstracto double getPrecioVisualizacion()
 *     - Método abstracto String getTipoContenido()
 *
 * 1.2 Subclases:
 *     Pelicula: getPrecioVisualizacion() según duración (base 500 + 10/min)
 *     Serie: temporadas, capitulosPorTemporada, getPrecioVisualizacion() por temporada
 *     Documental: getPrecioVisualizacion() fijo 300
 *     Corto: getPrecioVisualizacion() 150
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ContenidoFactory:
 *     Formato: "tipo|id|titulo|duracion|anio|genero|extras"
 *     tipo: PELICULA, SERIE, DOCUMENTAL, CORTO
 *
 * ========================================
 * PARTE 3: STRATEGY (CALIDAD)
 * ========================================
 *
 * 3.1 Interface CalidadStreamingStrategy:
 *     - int getResolucion() // 480, 720, 1080
 *     - double getFactorConsumoDatos() // 0.5, 1, 2
 *     - String getNombre()
 *
 * 3.2 SDStrategy, HDStrategy, FullHDStrategy
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorDuracionTotal: suma duración de todo el contenido
 * 4.2 VisitorConteoPorTipo: cuenta Película, Serie, etc.
 * 4.3 VisitorContenidoMasLargo: el de mayor duración
 * 4.4 VisitorIngresosPotenciales: suma getPrecioVisualizacion()
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaStreaming: cargar contenido, setCalidad, ejecutarVisitor, getResumen.
 * App: main con datos de ejemplo y reporte.
 *
 * SALIDA ESPERADA:
 * === STREAMING - CATÁLOGO ===
 * Contenidos: 12
 * Duración total: 2,450 min
 * Por tipo: Película 5 | Serie 3 | Documental 2 | Corto 2
 * Contenido más largo: Serie "Breaking Bad" (2,925 min)
 * Ingresos potenciales: $45,000
 */

public class Ejercicio94_Streaming {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Contenido + subclases
// TODO: ContenidoFactory
// TODO: CalidadStreamingStrategy + implementaciones
// TODO: ContenidoVisitor + visitors
// TODO: SistemaStreaming y App
