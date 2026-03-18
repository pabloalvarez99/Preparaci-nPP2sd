// ============================================
// INTEGRACION - MODULOS Y NAMESPACES
// ============================================
// Sistema de tienda online organizado en namespaces.

namespace Tienda {
    export interface Producto {
        id: number;
        nombre: string;
        precio: number;
        stock: number;
        categoria: string;
    }

    export namespace Catalogo {
        const productos: Producto[] = [];

        export function agregar(producto: Producto): void {
            // TODO
        }

        export function buscarPorId(id: number): Producto | undefined {
            // TODO
            return undefined;
        }

        export function buscarPorCategoria(categoria: string): Producto[] {
            // TODO
            return [];
        }

        export function listar(): Producto[] {
            // TODO
            return [];
        }
    }

    export namespace Carrito {
        interface ItemCarrito {
            producto: Producto;
            cantidad: number;
        }

        const items: ItemCarrito[] = [];

        export function agregar(productoId: number, cantidad: number): boolean {
            // TODO: busca en catalogo, verifica stock, agrega al carrito
            return false;
        }

        export function remover(productoId: number): boolean {
            // TODO
            return false;
        }

        export function total(): number {
            // TODO: suma precio * cantidad de cada item
            return 0;
        }

        export function listar(): ItemCarrito[] {
            // TODO
            return [];
        }

        export function vaciar(): void {
            // TODO
        }
    }

    export namespace Descuentos {
        export function porcentaje(subtotal: number, pct: number): number {
            // TODO: aplica descuento porcentual
            return 0;
        }

        export function envioGratis(subtotal: number, minimo: number): boolean {
            // TODO: retorna true si subtotal >= minimo
            return false;
        }
    }
}

// Pruebas
Tienda.Catalogo.agregar({ id: 1, nombre: "Laptop", precio: 999, stock: 5, categoria: "tech" });
Tienda.Catalogo.agregar({ id: 2, nombre: "Mouse", precio: 25, stock: 50, categoria: "tech" });
Tienda.Catalogo.agregar({ id: 3, nombre: "Libro TS", precio: 35, stock: 20, categoria: "libros" });

console.log(Tienda.Catalogo.buscarPorCategoria("tech"));
Tienda.Carrito.agregar(1, 1);
Tienda.Carrito.agregar(2, 2);
console.log("Total:", Tienda.Carrito.total()); // 999 + 50 = 1049
console.log("Envio gratis:", Tienda.Descuentos.envioGratis(Tienda.Carrito.total(), 500)); // true
