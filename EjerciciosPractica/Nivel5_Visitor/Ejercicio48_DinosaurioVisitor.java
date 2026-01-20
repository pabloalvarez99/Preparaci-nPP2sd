package Nivel5_Visitor;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 48: VISITOR DINOSAURIOS (TIPO EXAMEN)
 * ============================================
 *
 * OBJETIVO: Replicar el ejercicio de Jurassic World de tus exámenes.
 *           Incluye cálculos con fórmulas específicas.
 *
 * INSTRUCCIONES:
 * 1. Crear interface DinoVisitor con:
 *    - void visit(Tiranosaurio t)
 *    - void visit(Velociraptor v)
 *    - void visit(Triceratops tr)
 *    - void visit(Brachiosaurus b)
 *    - void visit(Pterodactilo p)
 *
 * 2. Crear clase abstracta Dinosaurio:
 *    - Atributos: id, nombre, peso, altura, velocidad, region
 *    - accept(DinoVisitor v)
 *    - getTipo(): String abstracto
 *    - getDieta(): String abstracto ("Carnívoro", "Herbívoro")
 *    - getAtributoEspecial(): double abstracto
 *
 * 3. Crear subclases:
 *
 *    Tiranosaurio:
 *    - Atributo: fuerzaMordida (newtons)
 *    - getTipo(): "Terópodo"
 *    - getDieta(): "Carnívoro"
 *
 *    Velociraptor:
 *    - Atributo: inteligencia (1-100)
 *    - getTipo(): "Terópodo"
 *    - getDieta(): "Carnívoro"
 *
 *    Triceratops:
 *    - Atributo: longitudCuernos
 *    - getTipo(): "Ceratópsido"
 *    - getDieta(): "Herbívoro"
 *
 *    Brachiosaurus:
 *    - Atributo: longitudCuello
 *    - getTipo(): "Saurópodo"
 *    - getDieta(): "Herbívoro"
 *
 *    Pterodactilo:
 *    - Atributo: envergaduraAlas
 *    - getTipo(): "Pterosaurio"
 *    - getDieta(): "Carnívoro"
 *
 * 4. Crear VisitorCantidadPorEspecie:
 *    - Cuenta dinosaurios por especie Y por región
 *    - getCantidadPorEspecie(): HashMap<String, Integer>
 *    - getCantidadPorRegion(): HashMap<String, Integer>
 *    - getResumen()
 *
 * 5. Crear VisitorMayorTasaAdaptacion:
 *    - Calcula tasa de adaptación con fórmula específica:
 *
 *    Para Carnívoros:
 *    tasa = (velocidad^2 / peso) * atributoEspecial / 1000
 *
 *    Para Herbívoros:
 *    tasa = (peso * altura) / (velocidad + 1) * atributoEspecial / 10000
 *
 *    - Encuentra el dinosaurio MEJOR ADAPTADO por tipo
 *    - getMejorAdaptadoCarnivoro(): Dinosaurio
 *    - getMejorAdaptadoHerbivoro(): Dinosaurio
 *
 * 6. Crear VisitorPeligrosidad:
 *    - Calcula índice de peligrosidad:
 *      * Carnívoros: peso * velocidad * atributo / 10000
 *      * Herbívoros: peso * atributo / 5000 (pueden defenderse)
 *    - Clasifica en: "Bajo", "Medio", "Alto", "Extremo"
 *    - getDinosauriosPorPeligrosidad(): HashMap
 *
 * 7. Crear VisitorReporteCientifico:
 *    - Genera reporte estilo paper científico
 *    - Estadísticas detalladas
 *    - Gráfico ASCII de distribución
 *
 * 8. En el main:
 *    - Cargar dinosaurios desde archivo
 *    - Aplicar todos los visitors
 *    - Mostrar dinosaurio mejor adaptado por tipo
 *
 * SALIDA ESPERADA:
 * === JURASSIC WORLD ANALYTICS ===
 *
 * Dinosaurios: 15
 *
 * --- Por Especie ---
 * Tiranosaurio: 2
 * Velociraptor: 5
 * Triceratops: 3
 * Brachiosaurus: 3
 * Pterodactilo: 2
 *
 * --- Por Región ---
 * Norte: 6
 * Sur: 4
 * Este: 3
 * Oeste: 2
 *
 * --- Tasa de Adaptación ---
 *
 * CARNÍVOROS:
 * | Dinosaurio      | Peso   | Vel  | Atrib | Tasa   |
 * |-----------------|--------|------|-------|--------|
 * | T-Rex "Rexy"    | 8000kg | 30   | 15000 | 1.687  |
 * | Velociraptor #3 | 80kg   | 60   | 95    | 4.275  |
 * | ...             |        |      |       |        |
 *
 * MEJOR ADAPTADO (Carnívoro): Velociraptor #3
 * Tasa: 4.275
 *
 * HERBÍVOROS:
 * | Dinosaurio      | Peso   | Alt  | Atrib | Tasa   |
 * |-----------------|--------|------|-------|--------|
 * | Brachiosaurus#1 | 50000  | 15   | 8     | 1.935  |
 * | Triceratops #2  | 10000  | 3    | 1.2   | 0.180  |
 *
 * MEJOR ADAPTADO (Herbívoro): Brachiosaurus #1
 * Tasa: 1.935
 *
 * --- Índice de Peligrosidad ---
 * Extremo: T-Rex "Rexy"
 * Alto: Velociraptor #1, #3, #5
 * Medio: Triceratops #1, #2
 * Bajo: Brachiosaurus (todos)
 */

public class Ejercicio48_DinosaurioVisitor {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface DinoVisitor

// TODO: Crear clase abstracta Dinosaurio y subclases

// TODO: Crear todos los visitors
