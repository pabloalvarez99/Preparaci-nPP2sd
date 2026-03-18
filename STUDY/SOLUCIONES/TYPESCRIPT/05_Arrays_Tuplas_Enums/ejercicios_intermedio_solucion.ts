/**
 * Ejercicios intermedio - Arrays, Tuplas y Enums (SOLUCION)
 * Tema 05: Metodos avanzados de arrays, enums de string, readonly.
 */

/**
 * Recibe un array de numeros y retorna el primer numero mayor que 10.
 * Si no hay ninguno, retorna undefined.
 * Usa el metodo .find().
 * @param nums - Array de numeros
 * @returns El primer numero mayor a 10 o undefined
 */
export function encontrarMayorQue10(nums: number[]): number | undefined {
  return nums.find((n) => n > 10);
}

/**
 * Recibe un array de arrays de numeros (number[][]) y retorna
 * un unico array "aplanado" con todos los numeros.
 * Ejemplo: aplanar([[1, 2], [3, 4], [5]]) => [1, 2, 3, 4, 5]
 * @param arrays - Array de arrays de numeros
 * @returns Array aplanado
 */
export function aplanar(arrays: number[][]): number[] {
  return arrays.flat();
}

/**
 * Define un enum de string para estados de un pedido.
 * Recibe un estado y retorna un mensaje descriptivo.
 * NOTA: El enum ya esta definido abajo.
 */
export enum EstadoPedido {
  Pendiente = "PENDIENTE",
  EnProceso = "EN_PROCESO",
  Enviado = "ENVIADO",
  Entregado = "ENTREGADO",
  Cancelado = "CANCELADO",
}

/**
 * Recibe un estado de pedido y retorna un mensaje legible.
 * Ejemplo: mensajeEstado(EstadoPedido.Enviado) => "Tu pedido ha sido enviado"
 * @param estado - Estado del pedido
 * @returns Mensaje descriptivo del estado
 */
export function mensajeEstado(estado: EstadoPedido): string {
  switch (estado) {
    case EstadoPedido.Pendiente:
      return "Tu pedido esta pendiente";
    case EstadoPedido.EnProceso:
      return "Tu pedido esta en proceso";
    case EstadoPedido.Enviado:
      return "Tu pedido ha sido enviado";
    case EstadoPedido.Entregado:
      return "Tu pedido ha sido entregado";
    case EstadoPedido.Cancelado:
      return "Tu pedido ha sido cancelado";
  }
}

/**
 * Recibe un array de numeros y retorna un array sin duplicados.
 * Ejemplo: eliminarDuplicados([1, 2, 2, 3, 3, 3]) => [1, 2, 3]
 * @param nums - Array con posibles duplicados
 * @returns Array sin duplicados
 */
export function eliminarDuplicados(nums: number[]): number[] {
  return [...new Set(nums)];
}

/**
 * Recibe un array de tuplas [string, number] representando productos y precios.
 * Retorna el nombre del producto mas caro.
 * Si el array esta vacio, retorna "".
 * @param productos - Array de tuplas [nombre, precio]
 * @returns Nombre del producto mas caro
 */
export function productoMasCaro(productos: [string, number][]): string {
  if (productos.length === 0) return "";
  return productos.reduce((max, curr) => (curr[1] > max[1] ? curr : max))[0];
}

function main(): void {
  console.log("mayor10:", encontrarMayorQue10([3, 7, 12, 5]));
  console.log("aplanar:", aplanar([[1, 2], [3, 4], [5]]));
  console.log("estado:", mensajeEstado(EstadoPedido.Enviado));
  console.log("unicos:", eliminarDuplicados([1, 2, 2, 3, 3, 3]));
  console.log("caro:", productoMasCaro([["Pan", 1.5], ["Leche", 2.0], ["Jamon", 5.0]]));
}

main();
