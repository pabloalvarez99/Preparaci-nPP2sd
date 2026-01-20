package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 53: SISTEMA HOSPITALARIO
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Hospital con pacientes, doctores, habitaciones y tratamientos.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * Persona (abstracta):
 * - id, nombre, edad, genero, telefono
 *
 * Paciente extends Persona:
 * - numeroSeguro, tipoSangre, alergias[]
 * - habitacionAsignada, doctorAsignado
 * - getTipoPaciente(): abstracto
 *
 * Subclases Paciente:
 * - PacienteEmergencia: nivelUrgencia (1-5), tiempoLlegada
 * - PacienteHospitalizado: diasInternado, habitacion
 * - PacienteConsultaExterna: especialidadRequerida, citaProgramada
 *
 * Doctor extends Persona:
 * - especialidad, numColegiado, turno
 * - ArrayList<Paciente> pacientesAsignados
 *
 * Habitacion:
 * - numero, piso, tipo ("individual", "doble", "UCI")
 * - precioPorDia, ocupada, paciente
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * PacienteFactory, DoctorFactory, HabitacionFactory
 * Cargar desde archivos respectivos
 *
 * ========================================
 * PARTE 3: STRATEGY (TRATAMIENTO)
 * ========================================
 *
 * Interface TratamientoStrategy:
 * - aplicar(Paciente p): String (descripción)
 * - getCosto(): double
 * - getDuracionDias(): int
 * - requiereHospitalizacion(): boolean
 *
 * Implementaciones:
 * - TratamientoMedicamento: receta, dosis
 * - TratamientoCirugia: tipoCirugia, equipo
 * - TratamientoTerapia: tipoTerapia, sesiones
 * - TratamientoCuidadosIntensivos: nivel, monitoreo24h
 *
 * ========================================
 * PARTE 4: STRATEGY (FACTURACIÓN)
 * ========================================
 *
 * Interface FacturacionStrategy:
 * - calcularTotal(Paciente p, int dias, ArrayList<Tratamiento>): double
 *
 * - FacturacionPrivada: precio completo
 * - FacturacionSeguro: copago según plan
 * - FacturacionPublica: subsidiado
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorCensoPacientes:
 * - Por tipo de paciente
 * - Por especialidad
 * - Por urgencia
 *
 * VisitorOcupacionHospital:
 * - Habitaciones ocupadas vs disponibles
 * - Ocupación por piso/tipo
 * - Ingresos proyectados
 *
 * VisitorCargaTrabajo:
 * - Pacientes por doctor
 * - Balanceo de carga
 * - Doctores sobrecargados
 *
 * VisitorCostosOperativos:
 * - Costo total tratamientos
 * - Por tipo de paciente
 * - Proyección mensual
 */

public class Ejercicio53_Hospital {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === HOSPITAL CENTRAL ===
         *
         * Pacientes: 85
         * - Emergencia: 12 (3 críticos)
         * - Hospitalizados: 45
         * - Consulta externa: 28
         *
         * Doctores: 15
         * Habitaciones: 60 (75% ocupación)
         *
         * Ingresos hoy: $125,000
         * Costos operativos: $80,000
         */
    }
}
