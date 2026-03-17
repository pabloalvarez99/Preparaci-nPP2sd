# Tema 10 - Tipos Avanzados

## Descripcion

Este modulo cubre los tipos avanzados de TypeScript: mapped types, conditional types, template literal types, utility types integrados, type guards y assertion functions. Estos conceptos permiten crear sistemas de tipos mas expresivos, seguros y reutilizables.

## Objetivos de Aprendizaje

Al completar este modulo seras capaz de:
- Crear y utilizar mapped types personalizados
- Implementar conditional types para logica a nivel de tipos
- Usar template literal types para manipulacion de strings a nivel de tipos
- Dominar los utility types integrados (Partial, Required, Pick, Omit, Record, Readonly, ReturnType, Parameters)
- Escribir type guards y assertion functions
- Combinar tipos avanzados para resolver problemas complejos

## Estructura de Archivos

```
10_Tipos_Avanzados/
├── ejercicios.ts              # Ejercicios generales de tipos avanzados
├── ejercicios_basico.ts       # Utility types basicos (Partial, Required, Pick, Omit)
├── ejercicios_intermedio.ts   # Mapped types y conditional types
├── ejercicios_avanzado.ts     # Template literal types y tipos recursivos
├── ejercicios_extra.ts        # Type guards y assertion functions
├── integracion.ts             # Proyecto: Sistema de validacion de esquemas tipado
└── README.md                  # Este archivo
```

## Contenido Detallado

### ejercicios.ts
Ejercicios generales que cubren:
- Uso de Partial, Required, Readonly
- Pick y Omit para seleccion de propiedades
- Record para crear diccionarios tipados
- ReturnType y Parameters para inferencia

### ejercicios_basico.ts
Nivel basico con utility types:
- Crear objetos parciales con Partial
- Forzar propiedades requeridas con Required
- Seleccionar subconjuntos con Pick y Omit
- Crear registros tipados con Record

### ejercicios_intermedio.ts
Nivel intermedio con mapped y conditional types:
- Crear mapped types personalizados
- Implementar conditional types
- Inferir tipos con `infer`
- Combinar mapped y conditional types

### ejercicios_avanzado.ts
Nivel avanzado con template literals y recursion:
- Template literal types para strings tipados
- Tipos recursivos
- Distribucion de tipos condicionales
- Tipos avanzados combinados

### ejercicios_extra.ts
Practica adicional con type guards:
- Type guards con `typeof` y `instanceof`
- Type guards personalizados con predicados
- Assertion functions
- Narrowing avanzado

### integracion.ts
**Proyecto: Sistema de Validacion de Esquemas Tipado**
Un sistema que combina todos los tipos avanzados para validar y transformar datos con seguridad de tipos completa.

## Ejemplos Clave

### Mapped Type
```typescript
type Opcional<T> = { [K in keyof T]?: T[K] };
```

### Conditional Type
```typescript
type EsString<T> = T extends string ? true : false;
```

### Template Literal Type
```typescript
type Evento = `on${Capitalize<string>}`;
```

### Type Guard
```typescript
function esNumero(valor: unknown): valor is number {
  return typeof valor === "number";
}
```

## Como Ejecutar

```bash
cd STUDY/TYPESCRIPT/10_Tipos_Avanzados
npx ts-node ejercicios.ts
npx ts-node ejercicios_basico.ts
npx ts-node ejercicios_intermedio.ts
npx ts-node ejercicios_avanzado.ts
npx ts-node ejercicios_extra.ts
npx ts-node integracion.ts
```

## Requisitos Previos

- Haber completado los temas 01-09
- Conocimiento solido de interfaces, types, generics y clases
- TypeScript 4.1+ (para template literal types)

---

**Version**: 1.0
**Tema**: 10 de 12 - Tipos Avanzados
