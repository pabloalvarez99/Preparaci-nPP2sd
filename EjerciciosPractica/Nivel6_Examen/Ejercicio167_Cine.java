package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 167: CINE (TIPO EXAMEN - COMPLETO)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Películas, salas, entradas y promociones.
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
 * 1.2 Subclases: General, 3D, VIP, Niño, Estudiante
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 EntradaFactory: "tipo|id|pelicula|sala|precio|horario"
 *
 * ========================================
 * PARTE 3: STRATEGY (PROMO)
 * ========================================
 *
 * 3.1 Interface PromoEntradaStrategy: double aplicar(Entrada e)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorRecaudacionTotal
 * 4.2 VisitorConteoPorTipo
 * 4.3 VisitorEntradaMasCara
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaCine: cargar entradas, setPromo, ejecutarVisitor.
 *
 * SALIDA ESPERADA:
 * === CINE ===
 * Entradas: 120
 * Recaudación: $1,850,000
 * Por tipo: General 80 | 3D 25 | VIP 15
 */

public class Ejercicio167_Cine {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Entrada + subclases, Factory, PromoEntradaStrategy, Visitor, SistemaCine
