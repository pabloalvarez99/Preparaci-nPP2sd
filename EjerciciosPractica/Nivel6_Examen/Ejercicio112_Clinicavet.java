package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 112: CLÍNICA VETERINARIA (TIPO EXAMEN)
 * ============================================
 *
 * Tiempo estimado: 75 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Gestión de mascotas, consultas y tratamientos en clínica veterinaria.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * 1.1 Clase abstracta Mascota con:
 *     - id, nombre, especie, edad, dueño, peso
 *     - accept(MascotaVisitor v)
 *     - Método abstracto double getCostoConsultaBase()
 *     - Método abstracto String getTipoMascota()
 *
 * 1.2 Subclases:
 *     Perro: raza, tamaño; getCostoConsultaBase() según tamaño
 *     Gato: indoor; getCostoConsultaBase() 15000
 *     Exotico: tipo (ave/roedor); getCostoConsultaBase() 20000
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * 2.1 MascotaFactory:
 *     Formato: "tipo|id|nombre|especie|edad|dueño|peso|extras"
 *     tipo: PERRO, GATO, EXOTICO
 *
 * ========================================
 * PARTE 3: STRATEGY (DESCUENTO)
 * ========================================
 *
 * 3.1 Interface DescuentoVeterinariaStrategy:
 *     - double aplicar(double costoBase, Mascota m)
 *     - String getNombre()
 *
 * 3.2 SinDescuento, DescuentoFidelidad (10% si antigüedad>2), DescuentoMultiMascota (15%)
 *
 * ========================================
 * PARTE 4: VISITOR
 * ========================================
 *
 * 4.1 VisitorIngresosConsultas: suma getCostoConsultaBase()
 * 4.2 VisitorConteoPorTipo: Perro, Gato, Exótico
 * 4.3 VisitorMascotaMayorPeso: la de mayor peso
 * 4.4 VisitorPorDueño: agrupa por dueño (cantidad)
 *
 * ========================================
 * PARTE 5: SISTEMA
 * ========================================
 *
 * SistemaClinica: cargar mascotas, setDescuento, ejecutarVisitor.
 * App: reporte ingresos, conteos, mascota mayor peso.
 *
 * SALIDA ESPERADA:
 * === CLÍNICA VETERINARIA ===
 * Mascotas: 12
 * Ingresos consultas (base): $185,000
 * Por tipo: Perro 6 | Gato 4 | Exótico 2
 * Mascota mayor peso: Perro Rex (35 kg)
 */

public class Ejercicio112_Clinicavet {

    public static void main(String[] args) {
        // TODO: Implementar sistema completo

    }
}

// TODO: Modelo Mascota + subclases
// TODO: MascotaFactory
// TODO: DescuentoVeterinariaStrategy + implementaciones
// TODO: MascotaVisitor + visitors
// TODO: SistemaClinica y App
