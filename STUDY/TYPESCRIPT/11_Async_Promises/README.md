# 11 - Async y Promises

Definicion:
Las Promises representan un valor que estara disponible en el futuro.
async/await es azucar sintactica sobre Promises que hace el codigo
asincrono mas legible. TypeScript tipa las Promises con Promise<T>.

Ejemplos:
```typescript
// Promise basica
function esperar(ms: number): Promise<string> {
    return new Promise(resolve => {
        setTimeout(() => resolve("listo"), ms);
    });
}

// async/await
async function obtenerDatos(): Promise<string[]> {
    const respuesta = await esperar(1000);
    return [respuesta];
}

// Promise.all - ejecutar en paralelo
const [a, b] = await Promise.all([esperar(100), esperar(200)]);
```

Archivos:
- README.md
- ejercicios.ts
- ejercicios_basico.ts
- ejercicios_intermedio.ts
- ejercicios_avanzado.ts
- ejercicios_extra.ts
- integracion.ts
