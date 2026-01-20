package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 07: SISTEMA DE EMPLEADOS
 * ============================================
 *
 * OBJETIVO: Practicar herencia con cálculos diferentes por subclase.
 *
 * INSTRUCCIONES:
 * 1. Crear clase base Empleado con:
 *    - Atributos protegidos: nombre, id, salarioBase
 *    - Constructor con parámetros
 *    - Getters
 *    - Método calcularSalario(): retorna salarioBase (será override)
 *    - Método mostrarInfo(): imprime datos básicos
 *
 * 2. Crear subclase Gerente que:
 *    - Agrega: bono (double), personalACargo (int)
 *    - calcularSalario(): salarioBase + bono + (personalACargo * 100)
 *    - Override mostrarInfo(): incluye bono y personal
 *
 * 3. Crear subclase Desarrollador que:
 *    - Agrega: lenguajePrincipal (String), aniosExperiencia (int)
 *    - calcularSalario(): salarioBase + (aniosExperiencia * 200)
 *    - Override mostrarInfo()
 *
 * 4. Crear subclase Vendedor que:
 *    - Agrega: ventasMensuales (double), comisionPorcentaje (double)
 *    - calcularSalario(): salarioBase + (ventasMensuales * comisionPorcentaje / 100)
 *    - Override mostrarInfo()
 *
 * 5. En el main:
 *    - Crear Gerente: "Ana", id 1, salario 5000, bono 1000, 5 personas
 *    - Crear Desarrollador: "Carlos", id 2, salario 3000, "Java", 4 años
 *    - Crear Vendedor: "María", id 3, salario 2000, ventas 10000, comisión 5%
 *    - Mostrar info y salario calculado de cada uno
 *    - Calcular nómina total
 *
 * SALIDA ESPERADA:
 * === GERENTE ===
 * Nombre: Ana | ID: 1
 * Salario Base: $5000.0
 * Bono: $1000.0 | Personal a cargo: 5
 * Salario Total: $6500.0
 *
 * === DESARROLLADOR ===
 * Nombre: Carlos | ID: 2
 * Salario Base: $3000.0
 * Lenguaje: Java | Experiencia: 4 años
 * Salario Total: $3800.0
 *
 * === VENDEDOR ===
 * Nombre: María | ID: 3
 * Salario Base: $2000.0
 * Ventas: $10000.0 | Comisión: 5.0%
 * Salario Total: $2500.0
 *
 * NÓMINA TOTAL: $12800.0
 */

public class Ejercicio07_Empleados {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Empleado (base)

// TODO: Crear clase Gerente extends Empleado

// TODO: Crear clase Desarrollador extends Empleado

// TODO: Crear clase Vendedor extends Empleado
