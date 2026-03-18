// ============================================
// SOLUCION INTEGRACION - ASYNC Y PROMISES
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
    await new Promise((resolve) => setTimeout(resolve, 50));
    return pedido.cantidad <= 10;
}

/**
 * Simula procesar pago.
 */
async function procesarPago(pedido: Pedido): Promise<string> {
    await new Promise((resolve) => setTimeout(resolve, 100));
    const transaccionId = `TXN-${pedido.id}-${Date.now()}`;
    return transaccionId;
}

/**
 * Simula enviar confirmacion por email.
 */
async function enviarConfirmacion(pedidoId: number, transaccionId: string): Promise<void> {
    await new Promise((resolve) => setTimeout(resolve, 50));
    console.log(`Confirmacion enviada para pedido ${pedidoId}, transaccion: ${transaccionId}`);
}

/**
 * Procesa un pedido completo: verifica stock -> procesa pago -> envia confirmacion.
 * Mide el tiempo total y retorna el resultado.
 */
async function procesarPedido(pedido: Pedido): Promise<ResultadoProceso> {
    const inicio = Date.now();

    try {
        // Paso 1: Verificar stock
        const hayStock = await verificarStock(pedido);
        if (!hayStock) {
            return {
                pedidoId: pedido.id,
                estado: "fallido",
                mensaje: `Stock insuficiente para ${pedido.producto} (cantidad: ${pedido.cantidad})`,
                tiempoMs: Date.now() - inicio
            };
        }

        // Paso 2: Procesar pago
        const transaccionId = await procesarPago(pedido);

        // Paso 3: Enviar confirmacion
        await enviarConfirmacion(pedido.id, transaccionId);

        return {
            pedidoId: pedido.id,
            estado: "completado",
            mensaje: `Pedido procesado exitosamente. Transaccion: ${transaccionId}`,
            tiempoMs: Date.now() - inicio
        };
    } catch (error) {
        return {
            pedidoId: pedido.id,
            estado: "fallido",
            mensaje: `Error: ${error instanceof Error ? error.message : String(error)}`,
            tiempoMs: Date.now() - inicio
        };
    }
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
    const inicio = Date.now();
    const resultados: ResultadoProceso[] = new Array(pedidos.length);
    const concurrencia = 3;
    let indiceActual = 0;

    async function worker(): Promise<void> {
        while (indiceActual < pedidos.length) {
            const miIndice = indiceActual++;
            resultados[miIndice] = await procesarPedido(pedidos[miIndice]);
        }
    }

    const workers: Promise<void>[] = [];
    for (let i = 0; i < Math.min(concurrencia, pedidos.length); i++) {
        workers.push(worker());
    }
    await Promise.all(workers);

    const completados = resultados.filter((r) => r.estado === "completado").length;
    const fallidos = resultados.filter((r) => r.estado === "fallido").length;

    return {
        resultados,
        completados,
        fallidos,
        tiempoTotalMs: Date.now() - inicio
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
    console.log("Resumen:", JSON.stringify(resumen, null, 2));
}
main();
