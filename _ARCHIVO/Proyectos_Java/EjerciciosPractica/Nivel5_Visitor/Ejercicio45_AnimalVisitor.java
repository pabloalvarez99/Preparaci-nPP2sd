package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 45: VISITOR DE ANIMALES (ZOOLÓGICO)
 * ============================================
 *
 * OBJETIVO: Visitor con conteo y clasificación.
 *
 * INSTRUCCIONES:
 * 1. Crear interface AnimalVisitor con:
 *    - void visit(Mamifero m)
 *    - void visit(Ave a)
 *    - void visit(Reptil r)
 *    - void visit(Pez p)
 *    - void visit(Anfibio an)
 *
 * 2. Crear clase abstracta Animal:
 *    - Atributos: nombre, especie, edad, peso, habitat
 *    - accept(AnimalVisitor v)
 *    - getClasificacion(): String abstracto
 *    - getAlimentacion(): String abstracto ("carnívoro", "herbívoro", "omnívoro")
 *
 * 3. Crear subclases con atributos específicos:
 *
 *    Mamifero:
 *    - gestacionMeses, esNocturno
 *
 *    Ave:
 *    - envergaduraAlas, puedeVolar
 *
 *    Reptil:
 *    - esSangrefría, venenoso
 *
 *    Pez:
 *    - esAguaDulce, profundidadMaxima
 *
 *    Anfibio:
 *    - tiempoEnAgua (%), metamorfosisCompleta
 *
 * 4. Crear VisitorCenso:
 *    - Cuenta animales por clasificación
 *    - getCensoPorTipo(): HashMap
 *    - getCensoTotal(): int
 *
 * 5. Crear VisitorAlimentacion:
 *    - Agrupa por tipo de alimentación
 *    - getCarnivoros(), getHerbivoros(), getOmnivoros()
 *    - getResumen()
 *
 * 6. Crear VisitorCostoMantenimiento:
 *    - Calcula costo mensual por animal según tipo y tamaño
 *    - Mamíferos: $500 base + peso * 2
 *    - Aves: $200 base + envergadura * 5
 *    - Reptiles: $150 base
 *    - Peces: $50 base
 *    - Anfibios: $100 base
 *    - getCostoTotal(), getCostoPorHabitat()
 *
 * 7. Crear VisitorEspeciesEnPeligro:
 *    - Lista de especies en peligro (hardcoded o por atributo)
 *    - Encuentra animales de esas especies
 *    - getAnimalesEnPeligro(): ArrayList
 *
 * 8. Crear VisitorCompatibilidadHabitat:
 *    - Analiza qué animales pueden coexistir
 *    - Considera: alimentación, temperamento, hábitat
 *
 * 9. En el main:
 *    - Crear zoológico con 20+ animales
 *    - Aplicar visitors
 *    - Generar reporte de gestión
 *
 * SALIDA ESPERADA:
 * === ZOOLÓGICO VISITOR ===
 *
 * --- Censo Animal ---
 * Mamíferos: 8
 *   - León (2)
 *   - Elefante (3)
 *   - Mono (3)
 * Aves: 6
 *   - Águila (2)
 *   - Pingüino (4)
 * Reptiles: 4
 *   - Cocodrilo (2)
 *   - Serpiente (2)
 * Peces: 10
 *   - Tiburón (1)
 *   - Pez payaso (9)
 * Anfibios: 2
 *   - Rana (2)
 *
 * TOTAL: 30 animales
 *
 * --- Por Alimentación ---
 * Carnívoros: 8
 * Herbívoros: 12
 * Omnívoros: 10
 *
 * --- Costo Mantenimiento Mensual ---
 * Mamíferos: $12,500
 * Aves: $1,800
 * Reptiles: $600
 * Peces: $500
 * Anfibios: $200
 * TOTAL: $15,600/mes
 *
 * --- Especies en Peligro ---
 * ⚠️ Elefante africano (3 ejemplares)
 * ⚠️ Tigre de bengala (1 ejemplar)
 * Total en conservación: 4 animales
 */

public class Ejercicio45_AnimalVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface AnimalVisitor

// TODO: Crear clase abstracta Animal y subclases

// TODO: Crear todos los visitors
