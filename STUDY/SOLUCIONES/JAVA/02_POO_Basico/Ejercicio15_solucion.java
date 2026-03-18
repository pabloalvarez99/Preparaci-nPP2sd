/*
 * ========================================
 * EJERCICIO 15: Navegacion entre Objetos (Referencias Bidireccionales)
 * DIFICULTAD: (Avanzado)
 * ========================================
 *
 * OBJETIVO:
 * Practicar la navegacion compleja entre objetos donde multiples objetos
 * se referencian entre si, creando una red de relaciones.
 *
 * CONCEPTO CLAVE:
 * REFERENCIAS BIDIRECCIONALES:
 * Empleado <-> Departamento
 * - Un Empleado conoce su Departamento
 * - Un Departamento conoce sus Empleados
 *
 * INSTRUCCIONES:
 * 1. Crea una clase "Departamento" con:
 *    - Atributos privados: nombre (String), empleados (ArrayList<Empleado>)
 *    - Constructor que reciba el nombre
 *    - Metodo "agregarEmpleado(Empleado emp)" - agrega y establece la relacion bidireccional
 *    - Metodo "calcularNominaTotal()" - suma los salarios de todos los empleados
 *    - Metodo "getEmpleados()" - retorna la lista de empleados
 *    - Metodo "getNombre()" - retorna el nombre del departamento
 *    - Metodo "mostrarEmpleados()" - muestra todos los empleados del departamento
 *
 * 2. Crea una clase "Empleado" con:
 *    - Atributos privados: nombre (String), salario (double), departamento (Departamento)
 *    - Constructor que reciba nombre y salario (departamento empieza en null)
 *    - Getters para todos los atributos
 *    - Metodo "setDepartamento(Departamento dept)" - establece el departamento
 *    - Metodo "cambiarDepartamento(Departamento nuevoDept)" - cambia de departamento
 *    - Metodo "aumentarSalario(double porcentaje)" - aumenta el salario (ej: 10 = 10%)
 *    - Metodo "mostrarInfo()" - muestra nombre, salario y departamento
 *
 * 3. Crea una clase "Empresa" con:
 *    - Atributo privado: departamentos (ArrayList<Departamento>)
 *    - Constructor sin parametros
 *    - Metodo "agregarDepartamento(Departamento dept)"
 *    - Metodo "buscarEmpleado(String nombre)" - busca en todos los departamentos
 *    - Metodo "calcularNominaTotal()" - suma la nomina de todos los departamentos
 *    - Metodo "departamentoConMasEmpleados()" - retorna el departamento mas grande
 *    - Metodo "mostrarEstructura()" - muestra todos los departamentos y sus empleados
 *
 * 4. En el main:
 *    - Crea una empresa
 *    - Crea 3 departamentos (IT, Ventas, RRHH)
 *    - Crea 7 empleados y asignalos a diferentes departamentos
 *    - Muestra la estructura de la empresa
 *    - Realiza cambios de departamento
 *    - Aumenta salarios
 *    - Muestra estadisticas
 *
 * CONCEPTOS NUEVOS:
 * - Referencias bidireccionales (A conoce a B, B conoce a A)
 * - Uso de "this" para referirse al objeto actual
 * - Navegacion compleja entre multiples niveles
 * - Sincronizacion de relaciones (mantener consistencia)
 * - Busqueda en estructuras anidadas
 */

import java.util.ArrayList;

// NOTA SOBRE EL ORDEN DE LAS CLASES:
// Empleado referencia a Departamento, y Departamento referencia a Empleado.
// En Java, si ambas clases estan en el mismo archivo, el compilador
// resuelve las referencias sin importar el orden. Pero por claridad,
// ponemos Empleado primero (es la clase mas simple).

class Empleado {
    private String nombre;
    private double salario;
    private Departamento departamento;  // Referencia al departamento (puede ser null)

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = null;  // Empieza sin departamento
    }

    // --- GETTERS ---
    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    // Establece el departamento (usado internamente por Departamento.agregarEmpleado)
    public void setDepartamento(Departamento dept) {
        this.departamento = dept;
    }

    // Cambia el empleado de un departamento a otro
    // CLAVE: Debe remover del departamento anterior y agregar al nuevo
    public void cambiarDepartamento(Departamento nuevoDept) {
        // 1. Remover del departamento actual (si tiene uno)
        if (this.departamento != null) {
            this.departamento.getEmpleados().remove(this);
        }
        // 2. Agregar al nuevo departamento (esto tambien hace setDepartamento)
        nuevoDept.agregarEmpleado(this);
    }

    // Aumenta el salario en un porcentaje dado (ej: 10 = 10%)
    public void aumentarSalario(double porcentaje) {
        this.salario += this.salario * (porcentaje / 100.0);
    }

    // Muestra toda la info del empleado
    public void mostrarInfo() {
        String deptNombre = (departamento != null) ? departamento.getNombre() : "Sin departamento";
        System.out.printf("    %s | Salario: $%.0f | Dept: %s%n", nombre, salario, deptNombre);
    }
}

class Departamento {
    private String nombre;
    private ArrayList<Empleado> empleados;

    public Departamento(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    // Agrega un empleado Y establece la relacion bidireccional
    // El empleado "conoce" su departamento, y el departamento "conoce" al empleado
    public void agregarEmpleado(Empleado emp) {
        // Evitar agregar duplicados
        if (!empleados.contains(emp)) {
            empleados.add(emp);
        }
        emp.setDepartamento(this);  // "this" = este departamento
    }

    // Suma los salarios de todos los empleados del departamento
    public double calcularNominaTotal() {
        double total = 0;
        for (int i = 0; i < empleados.size(); i++) {
            total += empleados.get(i).getSalario();
        }
        return total;
    }

    // Muestra todos los empleados del departamento
    public void mostrarEmpleados() {
        System.out.println("  Departamento: " + nombre + " (" + empleados.size() + " empleados)");
        if (empleados.isEmpty()) {
            System.out.println("    (Sin empleados)");
        }
        for (int i = 0; i < empleados.size(); i++) {
            empleados.get(i).mostrarInfo();
        }
        System.out.printf("  Nomina del departamento: $%.0f%n", calcularNominaTotal());
    }
}

class Empresa {
    private ArrayList<Departamento> departamentos;

    public Empresa() {
        this.departamentos = new ArrayList<>();
    }

    public void agregarDepartamento(Departamento dept) {
        departamentos.add(dept);
    }

    // Busca un empleado por nombre en TODOS los departamentos
    // Usa navegacion: Empresa -> Departamento -> Empleado
    public Empleado buscarEmpleado(String nombre) {
        for (int i = 0; i < departamentos.size(); i++) {
            ArrayList<Empleado> emps = departamentos.get(i).getEmpleados();
            for (int j = 0; j < emps.size(); j++) {
                if (emps.get(j).getNombre().equals(nombre)) {
                    return emps.get(j);
                }
            }
        }
        return null;  // No encontrado
    }

    // Suma la nomina de TODOS los departamentos
    public double calcularNominaTotal() {
        double total = 0;
        for (int i = 0; i < departamentos.size(); i++) {
            total += departamentos.get(i).calcularNominaTotal();
        }
        return total;
    }

    // Retorna el departamento con mas empleados
    public Departamento departamentoConMasEmpleados() {
        if (departamentos.isEmpty()) {
            return null;
        }
        Departamento mayor = departamentos.get(0);
        for (int i = 1; i < departamentos.size(); i++) {
            if (departamentos.get(i).getEmpleados().size() > mayor.getEmpleados().size()) {
                mayor = departamentos.get(i);
            }
        }
        return mayor;
    }

    // Muestra la estructura completa: todos los departamentos con sus empleados
    public void mostrarEstructura() {
        System.out.println("====== Estructura de la Empresa ======");
        for (int i = 0; i < departamentos.size(); i++) {
            departamentos.get(i).mostrarEmpleados();
            System.out.println();
        }
    }
}

public class Ejercicio15_solucion {
    public static void main(String[] args) {
        // 1. Crear empresa y departamentos
        Empresa empresa = new Empresa();

        Departamento it = new Departamento("IT");
        Departamento ventas = new Departamento("Ventas");
        Departamento rrhh = new Departamento("RRHH");

        empresa.agregarDepartamento(it);
        empresa.agregarDepartamento(ventas);
        empresa.agregarDepartamento(rrhh);

        // 2. Crear 7 empleados
        Empleado emp1 = new Empleado("Carlos Diaz", 1500000);
        Empleado emp2 = new Empleado("Ana Torres", 1800000);
        Empleado emp3 = new Empleado("Luis Rojas", 1200000);
        Empleado emp4 = new Empleado("Maria Lopez", 1600000);
        Empleado emp5 = new Empleado("Pedro Soto", 1400000);
        Empleado emp6 = new Empleado("Laura Vega", 1300000);
        Empleado emp7 = new Empleado("Diego Munioz", 1100000);

        // 3. Asignar a departamentos (esto crea la relacion bidireccional)
        it.agregarEmpleado(emp1);
        it.agregarEmpleado(emp2);
        it.agregarEmpleado(emp3);

        ventas.agregarEmpleado(emp4);
        ventas.agregarEmpleado(emp5);

        rrhh.agregarEmpleado(emp6);
        rrhh.agregarEmpleado(emp7);

        // 4. Mostrar estructura inicial
        empresa.mostrarEstructura();

        // 5. Verificar relacion bidireccional: desde el empleado, acceder al departamento
        System.out.println("--- Verificando relacion bidireccional ---");
        System.out.println(emp1.getNombre() + " pertenece a: " + emp1.getDepartamento().getNombre());
        System.out.println(emp4.getNombre() + " pertenece a: " + emp4.getDepartamento().getNombre());

        // 6. Cambiar de departamento: Luis Rojas pasa de IT a Ventas
        System.out.println("\n--- Cambiando a " + emp3.getNombre() + " de IT a Ventas ---");
        emp3.cambiarDepartamento(ventas);

        // 7. Aumentar salarios del departamento IT en 15%
        System.out.println("--- Aumento de 15% para IT ---");
        ArrayList<Empleado> empleadosIT = it.getEmpleados();
        for (int i = 0; i < empleadosIT.size(); i++) {
            empleadosIT.get(i).aumentarSalario(15);
        }

        // 8. Mostrar estructura actualizada
        System.out.println();
        empresa.mostrarEstructura();

        // 9. Buscar un empleado desde la empresa
        System.out.println("--- Buscando empleado ---");
        Empleado encontrado = empresa.buscarEmpleado("Maria Lopez");
        if (encontrado != null) {
            System.out.print("Encontrada: ");
            encontrado.mostrarInfo();
        } else {
            System.out.println("Empleado no encontrado");
        }

        // 10. Estadisticas
        System.out.println("\n====== Estadisticas ======");
        System.out.printf("Nomina total de la empresa: $%.0f%n", empresa.calcularNominaTotal());

        Departamento masGrande = empresa.departamentoConMasEmpleados();
        if (masGrande != null) {
            System.out.println("Departamento con mas empleados: " + masGrande.getNombre()
                    + " (" + masGrande.getEmpleados().size() + " empleados)");
        }
    }
}

/*
 * CONCEPTOS CLAVE DE ESTE EJERCICIO:
 *
 * 1. REFERENCIA BIDIRECCIONAL:
 *    - Departamento tiene ArrayList<Empleado> -> conoce sus empleados
 *    - Empleado tiene Departamento departamento -> conoce su departamento
 *    - Al agregar un empleado, se establecen AMBAS referencias.
 *
 * 2. USO DE "this":
 *    En Departamento.agregarEmpleado(): emp.setDepartamento(this);
 *    "this" se refiere al objeto Departamento actual que ejecuta el metodo.
 *
 * 3. CAMBIO DE DEPARTAMENTO (mantener consistencia):
 *    Al cambiar de departamento, hay que:
 *    a) Remover del departamento anterior (si tiene uno)
 *    b) Agregar al nuevo departamento
 *    c) Actualizar la referencia del empleado
 *    Si te olvidas de alguno, las relaciones quedan inconsistentes.
 *
 * 4. NAVEGACION MULTI-NIVEL:
 *    empresa -> departamentos -> empleados
 *    Para buscar un empleado desde la empresa, hay que recorrer
 *    todos los departamentos y dentro de cada uno, todos los empleados.
 *
 * 5. EVITAR DUPLICADOS:
 *    En agregarEmpleado() se verifica con contains() que el empleado
 *    no este ya en la lista antes de agregarlo.
 */
