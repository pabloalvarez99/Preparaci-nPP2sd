package Nivel6_Examen;

/**
 * ============================================
 * EJERCICIO 58: SISTEMA DE BIBLIOTECA
 * ============================================
 *
 * Tiempo estimado: 90 minutos
 * Patrones: Factory + Strategy + Visitor
 *
 * CONTEXTO:
 * Biblioteca con libros, usuarios, préstamos y multas.
 *
 * ========================================
 * PARTE 1: MODELO DE DATOS
 * ========================================
 *
 * MaterialBiblioteca (abstracta):
 * - id, titulo, autor, anioPublicacion
 * - disponible, ubicacion
 * - getDiasPrestamo(): abstracto
 * - getMultaDiaria(): abstracto
 *
 * Subclases:
 * - Libro: isbn, editorial, paginas, genero
 *   → préstamo 14 días, multa $5/día
 * - Revista: numero, periodicidad, temática
 *   → préstamo 7 días, multa $3/día
 * - DVD: duracion, clasificacion, formato
 *   → préstamo 3 días, multa $10/día
 * - AudioLibro: duracion, narrador, formato
 *   → préstamo 7 días, multa $5/día
 * - TesisDoctoral: universidad, tutor, especialidad
 *   → préstamo 30 días, multa $2/día
 *
 * Usuario:
 * - id, nombre, tipoUsuario ("estudiante", "profesor", "publico")
 * - prestamosActivos, historialPrestamos
 * - multasPendientes
 *
 * Prestamo:
 * - id, material, usuario, fechaPrestamo, fechaDevolucion
 * - fechaDevuelto, estado
 *
 * ========================================
 * PARTE 2: FACTORY
 * ========================================
 *
 * MaterialFactory: desde catalogo.csv
 * UsuarioFactory: desde usuarios.csv
 *
 * ========================================
 * PARTE 3: STRATEGY (MULTAS)
 * ========================================
 *
 * Interface MultaStrategy:
 * - calcularMulta(Prestamo p): double
 * - aplicarCondonacion(Usuario u): double
 *
 * Implementaciones:
 * - MultaNormal: diasRetraso * multaDiaria
 * - MultaGraduada: incrementa por semana
 * - MultaMaxima: tope máximo por material
 * - MultaEstudiante: 50% descuento
 * - MultaProfesor: condonación primera vez
 *
 * ========================================
 * PARTE 4: STRATEGY (RENOVACIÓN)
 * ========================================
 *
 * Interface RenovacionStrategy:
 * - puedeRenovar(Prestamo p): boolean
 * - diasAdicionales(): int
 *
 * - RenovacionEstandar: 1 vez, mismos días
 * - RenovacionProfesor: 3 veces, días x1.5
 * - SinRenovacion: materiales populares
 *
 * ========================================
 * PARTE 5: VISITOR
 * ========================================
 *
 * VisitorInventario:
 * - Total materiales por tipo
 * - Materiales disponibles vs prestados
 * - Materiales más solicitados
 *
 * VisitorMultasPendientes:
 * - Total multas por cobrar
 * - Usuarios morosos
 * - Proyección de recuperación
 *
 * VisitorUsoColeccion:
 * - Préstamos por mes
 * - Géneros más populares
 * - Autores más leídos
 * - Horarios pico
 *
 * VisitorRecomendaciones:
 * - Basado en historial usuario
 * - Materiales similares
 * - Novedades por interés
 */

public class Ejercicio58_Biblioteca {

    public static void main(String[] args) {
        // TODO: Implementar

        /*
         * === BIBLIOTECA MUNICIPAL ===
         *
         * Catálogo: 10,000 materiales
         * - Libros: 7,500
         * - Revistas: 1,500
         * - DVD: 500
         * - AudioLibros: 300
         * - Tesis: 200
         *
         * Usuarios: 2,500
         * Préstamos activos: 450
         * Multas pendientes: $3,200
         */
    }
}
