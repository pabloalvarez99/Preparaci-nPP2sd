package Nivel3_Factory;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 29: EMPLEADO FACTORY CON LÓGICA
 * ============================================
 *
 * OBJETIVO: Factory con lógica de negocio en la creación.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Empleado con:
 *    - Atributos: id, nombre, departamento, fechaIngreso
 *    - Método abstracto calcularSalario(): double
 *    - Método abstracto getNivelAcceso(): int (1-5)
 *    - Método abstracto getPuesto(): String
 *    - getAntiguedad(): int
 *
 * 2. Crear subclases con salarios base por departamento:
 *
 *    Desarrollador:
 *    - Atributos: lenguajes (ArrayList<String>), nivel ("junior", "mid", "senior")
 *    - Salario base: Junior $2500, Mid $4000, Senior $6000
 *    - + $200 por cada lenguaje adicional
 *    - + $100 por año de antigüedad
 *    - getNivelAcceso(): Junior 2, Mid 3, Senior 4
 *
 *    Gerente:
 *    - Atributos: personalACargo, presupuesto
 *    - Salario base: $5000
 *    - + $150 por persona a cargo
 *    - + 0.5% del presupuesto como bono
 *    - getNivelAcceso(): 5
 *
 *    Analista:
 *    - Atributos: especialidad, certificaciones
 *    - Salario base: $3500
 *    - + $300 por certificación
 *    - getNivelAcceso(): 3
 *
 *    Soporte:
 *    - Atributos: turno ("mañana", "tarde", "noche"), ticketsPromedio
 *    - Salario base: $2000
 *    - + 30% si turno noche
 *    - + $5 por ticket promedio mensual
 *    - getNivelAcceso(): 2
 *
 *    Practicante:
 *    - Atributos: universidad, carrera, horasSemanales
 *    - Salario: horasSemanales * $15
 *    - getNivelAcceso(): 1
 *
 * 3. Crear clase EmpleadoFactory con:
 *
 *    public static Empleado crearEmpleado(String tipo, String[] datos) {
 *        // La factory asigna automáticamente:
 *        // - ID único secuencial
 *        // - Departamento según tipo
 *        // - Fecha de ingreso actual
 *        // Luego crea el empleado específico con los datos extra
 *    }
 *
 *    // Datos departamentos
 *    private static String getDepartamento(String tipo) {
 *        switch(tipo) {
 *            case "desarrollador": return "IT";
 *            case "gerente": return "Dirección";
 *            case "analista": return "Operaciones";
 *            case "soporte": return "IT";
 *            case "practicante": return "RRHH";
 *        }
 *    }
 *
 * 4. Crear clase Empresa con:
 *    - contratarEmpleado(String tipo, String[] datos)
 *    - getNominaTotal(): double
 *    - getEmpleadosPorNivelAcceso(int nivel): ArrayList
 *    - getOrganigramaSimple(): imprime estructura
 *
 * 5. En el main:
 *    - Contratar empleados de cada tipo
 *    - Mostrar organigrama
 *    - Calcular nómina
 *
 * SALIDA ESPERADA:
 * === CONTRATANDO EMPLEADOS ===
 *
 * Contratando Desarrollador...
 * -> ID: EMP001
 * -> Departamento asignado: IT
 * -> Nivel: Senior
 * -> Lenguajes: [Java, Python, JavaScript]
 * -> Salario calculado: $6,900
 *
 * Contratando Gerente...
 * -> ID: EMP002
 * -> Departamento asignado: Dirección
 * -> Personal a cargo: 8
 * -> Presupuesto: $100,000
 * -> Salario calculado: $6,700
 *
 * ...
 *
 * === ORGANIGRAMA ===
 * EMPRESA XYZ
 * ├── Dirección
 * │   └── [5] Gerente: María López ($6,700)
 * ├── IT
 * │   ├── [4] Senior Dev: Carlos García ($6,900)
 * │   ├── [3] Mid Dev: Ana Martínez ($4,400)
 * │   └── [2] Soporte: Pedro Ruiz ($2,500)
 * ├── Operaciones
 * │   └── [3] Analista: Laura Sánchez ($4,400)
 * └── RRHH
 *     └── [1] Practicante: Juan Pérez ($600)
 *
 * === NÓMINA ===
 * Total empleados: 6
 * Nómina mensual: $25,500
 *
 * Por nivel de acceso:
 * - Nivel 5: 1 empleado
 * - Nivel 4: 1 empleado
 * - Nivel 3: 2 empleados
 * - Nivel 2: 1 empleado
 * - Nivel 1: 1 empleado
 */

public class Ejercicio29_EmpleadoFactory {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Empleado

// TODO: Crear Desarrollador, Gerente, Analista, Soporte, Practicante

// TODO: Crear EmpleadoFactory

// TODO: Crear clase Empresa
