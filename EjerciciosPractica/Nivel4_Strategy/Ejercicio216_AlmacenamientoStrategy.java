package Nivel4_Strategy;

import java.util.ArrayList;

/**
 * ============================================
 * EJERCICIO 216: STRATEGY DE ALMACENAMIENTO
 * ============================================
 *
 * OBJETIVO: Guardar/cargar datos en distintos "backends" (memoria, archivo simulado).
 *
 * INSTRUCCIONES:
 * 1. Crear interface AlmacenamientoStrategy con:
 *    - void guardar(String clave, String valor)
 *    - String cargar(String clave)
 *    - boolean existe(String clave)
 *    - String getTipo()
 *
 * 2. Crear implementaciones:
 *    - MemoriaStrategy: HashMap interno
 *    - ArchivoStrategy: simular con un HashMap que persiste "en archivo" (puede ser mismo map con prefijo "file:")
 *
 * 3. Crear clase Repositorio (Contexto):
 *    - AlmacenamientoStrategy estrategia
 *    - setEstrategia(AlmacenamientoStrategy s)
 *    - guardar(clave, valor), cargar(clave)
 *    - listarClaves(): si la estrategia lo soporta (añadir a interface opcional)
 *
 * 4. En el main:
 *    - Guardar en memoria, cargar; cambiar a "archivo" y guardar/cargar
 *
 * SALIDA ESPERADA:
 * [Memoria] Guardado 'config' = 'valor1'
 * [Memoria] Cargado 'config': valor1
 * [Archivo] Guardado 'config' = 'valor2'
 */

public class Ejercicio216_AlmacenamientoStrategy {

    public static void main(String[] args) {
        // TODO: Implementar aquí

    }
}

// TODO: Crear interface AlmacenamientoStrategy e implementaciones

// TODO: Crear clase Repositorio (Contexto)
