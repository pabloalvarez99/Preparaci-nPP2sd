package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 84: RESERVAS (POLIMORFISMO)
 * ============================================
 *
 * OBJETIVO: Reservas de distintos tipos con búsqueda y totales.
 *
 * INSTRUCCIONES:
 * 1. Crear clase abstracta Reserva con:
 *    - id, cliente, fecha, confirmada (boolean)
 *    - Método abstracto double getCostoTotal()
 *    - Método abstracto String getTipoReserva()
 *    - Método abstracto int getDuracionHoras()
 *    - confirmar(): pone confirmada = true
 *
 * 2. Crear subclases:
 *    - ReservaHotel: noches, precioPorNoche, habitacion
 *      getCostoTotal() = noches * precioPorNoche, duracion = noches * 24
 *
 *    - ReservaVuelo: origen, destino, precioPasaje, clase (economy/business)
 *      business: precio * 2.5, duracion según distancia (simplificado)
 *
 *    - ReservaRestaurante: comensales, precioPorPersona, horario
 *      getCostoTotal() = comensales * precioPorPersona, duracion = 2
 *
 *    - ReservaEvento: nombreEvento, precioEntrada, cantidadEntradas
 *      getCostoTotal() = cantidad * precioEntrada, duracion = 3
 *
 * 3. Crear clase SistemaReservas con:
 *    - ArrayList<Reserva> reservas
 *    - agregar(Reserva r)
 *    - getPorCliente(String cliente): ArrayList
 *    - getConfirmadas(): ArrayList
 *    - getIngresosTotales(): suma getCostoTotal() de confirmadas
 *    - getPorTipo(String tipo): ArrayList
 *    - getReservaMasCara(): la de mayor getCostoTotal()
 *    - listarPendientes(): no confirmadas
 *
 * 4. En el main:
 *    - Crear sistema con 1 hotel, 2 vuelos, 1 restaurante, 1 evento
 *    - Confirmar algunas
 *    - Mostrar ingresos totales
 *    - Reserva más cara y por cliente
 *
 * SALIDA ESPERADA:
 * === SISTEMA DE RESERVAS ===
 * Total reservas: 5 | Confirmadas: 3
 * Ingresos totales (confirmadas): $450,000
 * Reserva más cara: Vuelo Santiago-Madrid Business - $380,000
 * Reservas de Juan Pérez: 2 (Hotel, Restaurante)
 */

public class Ejercicio84_Reserva {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase abstracta Reserva y subclases

// TODO: Crear clase SistemaReservas
