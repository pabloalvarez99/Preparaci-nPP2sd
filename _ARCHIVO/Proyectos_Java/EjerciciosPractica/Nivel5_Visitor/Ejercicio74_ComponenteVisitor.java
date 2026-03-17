package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 74: VISITOR DE COMPONENTES (HARDWARE)
 * ============================================
 *
 * OBJETIVO: Visitor para calcular métricas sobre componentes de PC.
 *
 * INSTRUCCIONES:
 * 1. Crear interface ComponenteVisitor con:
 *    - void visit(Procesador p)
 *    - void visit(MemoriaRAM m)
 *    - void visit(Disco d)
 *    - void visit(TarjetaVideo t)
 *    - void visit(FuentePoder f)
 *
 * 2. Crear interface Componente con:
 *    - void accept(ComponenteVisitor v)
 *    - String getNombre()
 *    - double getConsumoWatts()
 *
 * 3. Crear clases que implementan Componente:
 *    - Procesador: nombre, nucleos, consumoWatts
 *    - MemoriaRAM: nombre, capacidadGB, consumoWatts
 *    - Disco: nombre, capacidadGB, esSSD, consumoWatts
 *    - TarjetaVideo: nombre, vramGB, consumoWatts
 *    - FuentePoder: nombre, potenciaWatts (no es consumo, es capacidad)
 *
 * 4. Crear VisitorConsumoTotal:
 *    - Suma getConsumoWatts() de todos (excepto FuentePoder que no consume)
 *    - getConsumoTotal(): double
 *    - getRecomendacionFuente(): "Recomendado: fuente de X Watts"
 *
 * 5. Crear VisitorMayorConsumidor:
 *    - Encuentra el componente que más consume
 *    - getComponente(): Componente
 *
 * 6. Crear VisitorCapacidadAlmacenamiento:
 *    - Suma capacidad de Disco (y opcional RAM como "volátil")
 *    - getCapacidadTotalGB(): double (solo discos)
 *
 * 7. Crear VisitorResumen:
 *    - Cuenta cuántos de cada tipo
 *    - getResumen(): String
 *
 * 8. En el main:
 *    - Crear PC con 1 procesador, 2 RAM, 1 disco, 1 tarjeta, 1 fuente
 *    - Aplicar visitors
 *    - Verificar que consumo total < potencia de fuente
 *
 * SALIDA ESPERADA:
 * === CONSUMO TOTAL ===
 * Consumo total: 350 W
 * Recomendado: fuente de 500 W o superior
 *
 * === MAYOR CONSUMIDOR ===
 * Mayor consumidor: Tarjeta RTX 3060 (170 W)
 *
 * === ALMACENAMIENTO ===
 * Capacidad total: 1024 GB (1 TB)
 *
 * === RESUMEN ===
 * Procesadores: 1 | RAM: 2 | Discos: 1 | Tarjetas: 1 | Fuentes: 1
 */

public class Ejercicio74_ComponenteVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface ComponenteVisitor y Componente

// TODO: Crear clases Procesador, MemoriaRAM, Disco, TarjetaVideo, FuentePoder

// TODO: Crear VisitorConsumoTotal, VisitorMayorConsumidor, VisitorCapacidadAlmacenamiento, VisitorResumen
