/**
 * Integracion - Arrays, Tuplas y Enums (SOLUCION)
 * Tema 05: Ejercicio integrador que combina arrays, tuplas y enums.
 *
 * Escenario: Sistema de gestion de inventario de una tienda.
 */

export enum Categoria {
  Electronica = "ELECTRONICA",
  Ropa = "ROPA",
  Alimentos = "ALIMENTOS",
  Hogar = "HOGAR",
}

/**
 * Un producto se representa como una tupla:
 * [nombre: string, precio: number, cantidad: number, categoria: Categoria]
 */
type Producto = [string, number, number, Categoria];

/**
 * Recibe un array de productos y una categoria.
 * Retorna un array con solo los productos de esa categoria,
 * ordenados por precio de menor a mayor.
 * @param productos - Array de productos (tuplas)
 * @param categoria - Categoria a filtrar
 * @returns Productos filtrados y ordenados por precio
 */
export function filtrarPorCategoria(
  productos: Producto[],
  categoria: Categoria
): Producto[] {
  return productos
    .filter((p) => p[3] === categoria)
    .sort((a, b) => a[1] - b[1]);
}

/**
 * Recibe un array de productos y retorna el valor total del inventario
 * (precio * cantidad de cada producto, sumados).
 * @param productos - Array de productos
 * @returns Valor total del inventario
 */
export function valorInventario(productos: Producto[]): number {
  return productos.reduce((total, p) => total + p[1] * p[2], 0);
}

function main(): void {
  const inventario: Producto[] = [
    ["Laptop", 999, 5, Categoria.Electronica],
    ["Camiseta", 25, 50, Categoria.Ropa],
    ["Arroz", 2, 100, Categoria.Alimentos],
    ["Telefono", 699, 10, Categoria.Electronica],
    ["Lampara", 45, 20, Categoria.Hogar],
  ];

  console.log("electronica:", filtrarPorCategoria(inventario, Categoria.Electronica));
  console.log("valorTotal:", valorInventario(inventario));
}

main();
