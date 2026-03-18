// ============================================
// INTEGRACION - ASYNC Y PROMISES
// ============================================
// Sistema de procesamiento de pedidos asincrono.

interface Pedido {
    id: number;
    producto: string;
    cantidad: number;
    precio: number;
}

interface ResultadoProceso {
    pedidoId: number;
    estado: "completado" | "fallido";
    mensaje: string;
    tiempoMs: number;
}

/**
 * Simula verificar stock (puede fallar aleatoriamente).
 */
async function verificarStock(pedido: Pedido): Promise<boolean> {
    // TODO: simula delay y retorna true si cantidad <= 10
    return false;
}

/**
 * Simula procesar pago.
 */
async function procesarPago(pedido: Pedido): Promise<string> {
    // TODO: simula delay y retorna un id de transaccion
    return "";
}

/**
 * Simula enviar confirmacion por email.
 */
async function enviarConfirmacion(pedidoId: number, transaccionId: string): Promise<void> {
    // TODO: simula delay
}

/**
 * Procesa un pedido completo: verifica stock -> procesa pago -> envia confirmacion.
 * Mide el tiempo total y retorna el resultado.
 */
async function procesarPedido(pedido: Pedido): Promise<ResultadoProceso> {
    // TODO: ejecuta los 3 pasos en secuencia, maneja errores
    return {
        pedidoId: pedido.id,
        estado: "fallido",
        mensaje: "no implementado",
        tiempoMs: 0
    };
}

/**
 * Procesa multiples pedidos en paralelo (maximo 3 a la vez).
 * Retorna un resumen con totales.
 */
async function procesarLote(pedidos: Pedido[]): Promise<{
    resultados: ResultadoProceso[];
    completados: number;
    fallidos: number;
    tiempoTotalMs: number;
}> {
    // TODO: procesa en paralelo con limite de concurrencia
    return {
        resultados: [],
        completados: 0,
        fallidos: 0,
        tiempoTotalMs: 0
    };
}

// Pruebas
async function main() {
    const pedidos: Pedido[] = [
        { id: 1, producto: "Laptop", cantidad: 1, precio: 999 },
        { id: 2, producto: "Mouse", cantidad: 5, precio: 25 },
        { id: 3, producto: "Teclado", cantidad: 2, precio: 75 },
        { id: 4, producto: "Monitor", cantidad: 15, precio: 400 }, // stock insuficiente
    ];

    const resumen = await procesarLote(pedidos);
    console.log("Resumen:", resumen);
}
main();
