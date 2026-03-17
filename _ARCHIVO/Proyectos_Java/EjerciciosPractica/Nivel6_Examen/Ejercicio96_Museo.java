package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 96: SISTEMA MUSEO (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Gestión de obras, salas y visitantes en un museo.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Obra con:
 *     - id, titulo, autor, anio, sala
 *     - accept(ObraVisitor v)
 *     - Método abstracto double getValorAsegurado()
 *     - Método abstracto String getTipoObra()
 *
 * 1.2 Subclases:
 *     Pintura: tecnica (oleo/acrilico), dimensiones
 *     Escultura: material, peso
 *     Fotografia: impresion (papel/digital)
 *     Instalacion: requiereMantenimiento (boolean)
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 ObraFactory:
 *     Formato: "tipo|id|titulo|autor|anio|sala|extras"
 *     tipo: PINTURA, ESCULTURA, FOTOGRAFIA, INSTALACION
 *
 * ========================================
 * PARTE 3: STRATEGY (ENTRADA)
 * ========================================
 *
 * 3.1 Interface EntradaMuseoStrategy:
 *     - double getPrecio()
 *     - String getTipoVisitante()
 *
 * 3.2 General: 5000, Estudiante: 2500, Niño: 1000, AdultoMayor: 2000, Gratis: 0
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorValorTotalObras: suma getValorAsegurado()
 * 4.2 VisitorConteoPorSala: agrupa por sala
 * 4.3 VisitorObraMasValiosa: mayor getValorAsegurado()
 * 4.4 VisitorConteoPorTipo: Pintura, Escultura, etc.
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaMuseo: cargar obras, setEntrada, ejecutarVisitor.
 * App: reporte valor colección, por sala, obra más valiosa.
 *
 * SALIDA ESPERADA:
 * === MUSEO - COLECCIÓN ===
 * Obras: 25
 * Valor total asegurado: $450,000,000
 * Por sala: Sala 1 (8) | Sala 2 (6) | Sala 3 (11)
 * Obra más valiosa: Pintura "La noche estrellada" - $80,000,000
 * Por tipo: Pintura 12 | Escultura 5 | Fotografía 4 | Instalación 4
 */

public class Ejercicio96_Museo {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Obra + subclases
// TODO: ObraFactory
// TODO: EntradaMuseoStrategy + implementaciones
// TODO: ObraVisitor + visitors
// TODO: SistemaMuseo y App
