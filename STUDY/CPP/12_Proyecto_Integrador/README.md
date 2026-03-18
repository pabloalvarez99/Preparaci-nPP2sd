# 12 - Proyecto Integrador: Task Management System

## Descripcion
Proyecto final que combina TODOS los temas anteriores en un sistema completo
de gestion de tareas. Cada archivo construye una parte del sistema.

## Arquitectura
```
Tarea (struct) + Enums (Prioridad, Estado, Categoria)
  -> GestorTareas (clase con CRUD basico)
    -> Filtros, ordenamiento, busqueda, estadisticas
      -> EventBus (sistema de eventos y notificaciones)
        -> Serialización (exportar/importar CSV)
          -> Sistema completo integrado
```

## Conceptos usados
- Structs, enums, clases, herencia, polimorfismo
- Templates, STL (vector, map, set, algorithm)
- Manejo de errores (try/catch, excepciones custom)
- I/O de archivos (fstream, CSV)
- Punteros, referencias, memoria dinamica

## Archivos
| Archivo | Parte | Descripcion |
|---------|-------|-------------|
| ejercicios.cpp | Base | Structs/enums base + CRUD basico |
| ejercicios_basico.cpp | Core | Clase GestorTareas: crear, obtener, listar, eliminar |
| ejercicios_intermedio.cpp | Logica | Filtros, ordenamiento, busqueda, estadisticas |
| ejercicios_avanzado.cpp | Eventos | EventBus, notificaciones, verificador vencimientos |
| ejercicios_extra.cpp | Persistencia | Serializar/exportar CSV, reporte de tareas |
| integracion.cpp | Completo | Sistema completo con Repository, EventBus, Service |
