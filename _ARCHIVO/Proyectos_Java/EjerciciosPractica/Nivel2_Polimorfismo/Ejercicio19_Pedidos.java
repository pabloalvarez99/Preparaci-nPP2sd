package Nivel2_Polimorfismo;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 19: SISTEMA DE PEDIDOS
 * ============================================
 *
 * OBJETIVO: Practicar búsquedas con múltiples criterios y relaciones.
 *
 * INSTRUCCIONES:
 * 1. Crear clase Cliente con:
 *    - Atributos: id, nombre, email, tipo ("Regular", "VIP", "Empresa")
 *    - Constructor, getters
 *    - getDescuento(): 0% Regular, 10% VIP, 15% Empresa
 *
 * 2. Crear clase ItemPedido con:
 *    - Atributos: producto (String), cantidad, precioUnitario
 *    - getSubtotal(): cantidad * precioUnitario
 *
 * 3. Crear clase Pedido con:
 *    - Atributos: numeroPedido, cliente, fecha (String "YYYY-MM-DD"),
 *                 ArrayList<ItemPedido> items, estado ("Pendiente", "Enviado", "Entregado")
 *    - getSubtotal(): suma de subtotales de items
 *    - getDescuento(): subtotal * cliente.getDescuento() / 100
 *    - getTotal(): subtotal - descuento
 *    - getCantidadItems(): suma de cantidades
 *
 * 4. Crear clase SistemaPedidos con:
 *    - ArrayList<Pedido> pedidos
 *
 *    Búsquedas:
 *    - buscarPorCliente(String clienteId): ArrayList<Pedido>
 *    - buscarPorFecha(String fecha): ArrayList<Pedido>
 *    - buscarPorRangoFechas(String desde, String hasta): ArrayList<Pedido>
 *    - buscarPorEstado(String estado): ArrayList<Pedido>
 *    - buscarPorMontoMinimo(double monto): ArrayList<Pedido>
 *
 *    Estadísticas:
 *    - getTotalVentas(): double
 *    - getTotalVentasPorCliente(String clienteId): double
 *    - getTotalVentasPorFecha(String fecha): double
 *    - getPromedioVentaPorPedido(): double
 *    - getPedidoMayor(): Pedido
 *    - getClienteMasCompras(): Cliente
 *
 *    Reportes:
 *    - getVentasPorMes(): imprime total vendido por cada mes
 *    - getVentasPorTipoCliente(): imprime total por tipo
 *    - getPedidosPendientes(): ArrayList
 *
 * 5. En el main:
 *    - Crear 5 clientes de diferentes tipos
 *    - Crear 15+ pedidos con fechas variadas
 *    - Ejecutar todas las búsquedas y estadísticas
 *
 * SALIDA ESPERADA:
 * === TODOS LOS PEDIDOS (15) ===
 * #001 - Cliente: Juan (Regular) - 2024-01-15 - $150.00 - Entregado
 * #002 - Cliente: Empresa ABC (Empresa) - 2024-01-20 - $2,500.00 - Enviado
 * ...
 *
 * === BÚSQUEDAS ===
 * Pedidos de "Empresa ABC": 4 pedidos ($8,500.00 total)
 * Pedidos 2024-01-20: 3 pedidos
 * Pedidos enero 2024: 8 pedidos
 * Pedidos > $1000: 5 pedidos
 * Pedidos pendientes: 3 pedidos
 *
 * === ESTADÍSTICAS ===
 * Total ventas: $25,750.00
 * Promedio por pedido: $1,716.67
 * Pedido mayor: #007 ($3,200.00)
 * Cliente con más compras: Empresa ABC (4 pedidos, $8,500.00)
 *
 * === REPORTES ===
 * Ventas por mes:
 * - Enero 2024: $12,500.00
 * - Febrero 2024: $8,750.00
 * - Marzo 2024: $4,500.00
 *
 * Ventas por tipo cliente:
 * - Regular: $5,200.00 (35%)
 * - VIP: $8,050.00 (40%)
 * - Empresa: $12,500.00 (25%)
 */

public class Ejercicio19_Pedidos {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear clase Cliente

// TODO: Crear clase ItemPedido

// TODO: Crear clase Pedido

// TODO: Crear clase SistemaPedidos
