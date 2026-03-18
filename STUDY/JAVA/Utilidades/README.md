# Utilidades

Scripts y clases auxiliares para compilar, ejecutar y verificar los ejercicios del proyecto.

## Scripts

- `compilar.bat` - Compila y ejecuta un ejercicio especifico
- `verificar.bat` - Verifica que todos los archivos compilen correctamente
- `limpiar.bat` - Elimina archivos .class generados por la compilacion
- `limpiar_ejercicios.py` - Script Python para limpieza avanzada de ejercicios

## Clases auxiliares

- `DatosPrueba.java` - Datos de prueba basicos para ejercicios
- `DatosPruebaAvanzados.java` - Datos de prueba para ejercicios avanzados
- `DatosPruebaMuyAvanzados.java` - Datos de prueba para ejercicios complejos
- `EjemploPrueba.java` - Ejemplo de como usar los datos de prueba
- `VerDatosPrueba.java` - Visualizador de datos de prueba disponibles
- `TestRunner.java` - Ejecutor de tests para validar soluciones

## Como usar

```bash
# Compilar y ejecutar un ejercicio
Utilidades\compilar.bat 02_POO_Basico 10

# Verificar que todo compila
Utilidades\verificar.bat all

# Limpiar archivos .class
Utilidades\limpiar.bat
```

## Datos de prueba

Las clases DatosPrueba proporcionan objetos y colecciones precargadas para no tener que crear datos manualmente en cada ejercicio.
