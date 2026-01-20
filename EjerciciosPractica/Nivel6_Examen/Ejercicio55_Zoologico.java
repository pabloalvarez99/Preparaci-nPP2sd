package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 55: ZOOLÓGICO MUNICIPAL
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Zoológico con animales, hábitats, cuidadores y visitantes.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Animal (abstracta):
 * - id, nombre, especie, edad, peso, sexo
 * - habitat, cuidadorAsignado
 * - getTipoAlimentacion(): abstracto
 * - getSonido(): abstracto
 * - getPeligrosidad(): abstracto (1-5)
 *
 * Subclases (por clase):
 * - Mamifero: gestacionMeses, temperatura corporal
 * - Ave: envergaduraAlas, puedeVolar
 * - Reptil: venenoso, tipoEscamas
 * - Pez: tipoAgua ("dulce", "salada"), profundidad
 * - Anfibio: metamorfosis, toxinas
 *
 * Habitat:
 * - id, nombre, tipo, capacidad, clima
 * - ArrayList<Animal> animales
 *
 * Cuidador:
 * - id, nombre, especialidad
 * - ArrayList<Animal> animalesACargo
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * AnimalFactory: desde animales.txt
 * HabitatFactory: desde habitats.txt
 *
 * ========================================
 * PARTE 3: STRATEGY (ALIMENTACIÓN)
 * ========================================
 *
 * Interface AlimentacionStrategy:
 * - alimentar(Animal a): String
 * - getCostoDiario(Animal a): double
 * - getHorarios(): String[]
 *
 * Implementaciones:
 * - AlimentacionCarnivora: carne, frecuencia 1-2 veces
 * - AlimentacionHerbivora: vegetales, frecuencia 3-4 veces
 * - AlimentacionOmnivora: mixto
 * - AlimentacionEspecializada: dietas específicas (pandas, koalas)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * VisitorCensoAnimal:
 * - Total por especie
 * - Total por clase (mamífero, ave, etc.)
 * - Especies en peligro
 *
 * VisitorCostoMantenimiento:
 * - Alimentación diaria
 * - Cuidado veterinario
 * - Mantenimiento hábitat
 * - Total mensual/anual
 *
 * VisitorInformeTuristico:
 * - Animales más populares
 * - Recorrido sugerido
 * - Horarios de alimentación pública
 *
 * VisitorConservacion:
 * - Programas de reproducción
 * - Animales nacidos este año
 * - Liberaciones programadas
 */

public class Ejercicio55_Zoologico {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === ZOOLÓGICO MUNICIPAL ===
         *
         * Animales: 150
         * Hábitats: 20
         * Cuidadores: 25
         *
         * Costo operación diario: $15,000
         * Visitantes promedio: 2,000/día
         * Ingresos estimados: $40,000/día
         */
    }
}
