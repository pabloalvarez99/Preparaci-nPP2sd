# Plan de Estudio - Programación Orientada a Objetos (PP2)

## Análisis del Formato de Evaluación

### Estructura del Examen (3 horas)

| Sección | Puntaje | Descripción |
|---------|---------|-------------|
| **Problema 1: Ruteo** | 0.3 (30%) | Seguir ejecución de código, Factory/Singleton, GUI Swing |
| **Problema 2: Desarrollo** | 0.7 (70%) | Implementación completa con patrones de diseño |

### Requisitos del Problema Principal
- **Diagrama de clases**: 20% del puntaje
- **Código Java**: 80% del puntaje
- **Patrón Visitor**: OBLIGATORIO
- **Herencia**: OBLIGATORIA
- **Sistema**: Arquitectura con clase Sistema
- **Sin ciclos anidados**: Usar funciones auxiliares

---

## Conceptos Clave a Dominar

### 1. Patrón Visitor (CRÍTICO - Aparece en TODOS los exámenes)

```java
// Interface Visitor
public interface DinosaurioVisitor {
    void visit(Tiranosaurio t);
    void visit(Triceratops t);
    void visit(Velociraptor v);
    void visit(Brachiosaurus b);
}

// Clase abstracta con accept
public abstract class Dinosaurio {
    protected String id;
    protected double peso, altura, velocidad;
    protected String region;

    public abstract void accept(DinosaurioVisitor v);
}

// Subclase implementa accept
public class Tiranosaurio extends Dinosaurio {
    private int cicatrices;

    @Override
    public void accept(DinosaurioVisitor v) {
        v.visit(this);  // CLAVE: pasa "this" al visitor
    }
}

// Visitor concreto
public class VisitorMayorTasa implements DinosaurioVisitor {
    private Dinosaurio mayorTasa = null;
    private double maxTasa = 0;

    @Override
    public void visit(Tiranosaurio t) {
        double tasa = t.getPeso() / Math.pow(t.getAltura(), t.getCicatrices());
        if (tasa > maxTasa) {
            maxTasa = tasa;
            mayorTasa = t;
        }
    }
    // ... otros visit()
}
```

### 2. Patrón Factory

```java
public class DinosaurioFactory {
    public Dinosaurio crearDinosaurio(String[] partes) {
        String especie = partes[1];
        switch(especie) {
            case "Tiranosaurio": return new Tiranosaurio(partes);
            case "Triceratops": return new Triceratops(partes);
            case "Velociraptor": return new Velociraptor(partes);
            case "Brachiosaurus": return new Brachiosaurus(partes);
            default: return null;
        }
    }
}
```

### 3. Patrón Singleton

```java
public class Sistema {
    private static Sistema instance = null;
    private ArrayList<Dinosaurio> dinosaurios;

    private Sistema() {
        dinosaurios = new ArrayList<>();
    }

    public static Sistema getInstance() {
        if (instance == null) {
            instance = new Sistema();
        }
        return instance;
    }
}
```

### 4. Fórmulas de Tasa de Adaptación (Ejemplo Examen)

| Especie | Fórmula |
|---------|---------|
| Tiranosaurio | `peso / altura^cicatrices` |
| Triceratops | Helechos: `(peso * velocidad) / 2`, Cicadáceas: `(peso * velocidad) / 3` |
| Velociraptor | `distanciaRecorrida / velocidad` |
| Brachiosaurus | `(altura - largoCuello) * peso` |

---

## Plan de Ejercicios (60 ejercicios + 10 de Ruteo)

### PARTE A: Ejercicios de Ruteo (NUEVO - Vale 30% del examen)

Los ejercicios de ruteo están en: `EjerciciosPractica/Nivel0_Ruteo/`

| # | Ejercicio | Conceptos |
|---|-----------|-----------|
| R1 | Ruteo básico con herencia | Llamadas a super(), override |
| R2 | Ruteo con Factory simple | Switch, creación de objetos |
| R3 | Ruteo con Singleton | getInstance(), estado compartido |
| R4 | Ruteo con Visitor | Double dispatch, accept/visit |
| R5 | Ruteo con Strategy | Cambio de comportamiento |
| R6 | Ruteo GUI - BorderLayout | Posiciones NORTH, SOUTH, etc. |
| R7 | Ruteo GUI - BoxLayout | PAGE_AXIS, LINE_AXIS |
| R8 | Ruteo GUI - GridLayout | Filas y columnas |
| R9 | Ruteo Factory abstracta | Como el examen real |
| R10 | Ruteo combinado completo | Factory + Singleton + GUI |

### PARTE B: Ejercicios de Implementación

#### Nivel 1: Fundamentos POO (Ejercicios 01-10)
- Clases, objetos, encapsulación
- Herencia básica
- Clases abstractas
- Override de métodos

#### Nivel 2: Polimorfismo y Colecciones (Ejercicios 11-20)
- ArrayList con tipos polimórficos
- Búsquedas y filtros
- Iteración sobre colecciones

#### Nivel 3: Interfaces y Factory (Ejercicios 21-30)
- Interfaces como contratos
- Factory Pattern
- Lectura de archivos CSV/TXT

#### Nivel 4: Strategy Pattern (Ejercicios 31-40)
- Interface Strategy
- Implementaciones intercambiables
- Singleton en strategies

#### Nivel 5: Visitor Pattern (Ejercicios 41-50)
- Interface Visitor con visit() sobrecargado
- Método accept() en jerarquía
- Visitors para estadísticas y búsquedas

#### Nivel 6: Ejercicios Tipo Examen (Ejercicios 51-60)
- Combinación de todos los patrones
- Estructura idéntica al examen real

---

## Estructura de Solución Tipo Examen

```
src/
├── modelo/
│   ├── Dinosaurio.java          (abstracta)
│   ├── Tiranosaurio.java
│   ├── Triceratops.java
│   ├── Velociraptor.java
│   └── Brachiosaurus.java
├── factory/
│   └── DinosaurioFactory.java
├── visitor/
│   ├── DinosaurioVisitor.java   (interface)
│   ├── VisitorContador.java
│   ├── VisitorExtremos.java
│   └── VisitorMayorTasa.java
├── sistema/
│   ├── Sistema.java             (interface)
│   └── SistemaImpl.java         (singleton)
└── App.java
```

---

## Diagrama de Clases (20% del examen)

```
┌─────────────────────────────────────────────────────────────┐
│                    <<interface>>                            │
│                  DinosaurioVisitor                          │
├─────────────────────────────────────────────────────────────┤
│ + visit(Tiranosaurio t): void                               │
│ + visit(Triceratops t): void                                │
│ + visit(Velociraptor v): void                               │
│ + visit(Brachiosaurus b): void                              │
└─────────────────────────────────────────────────────────────┘
                              △
                              │ implements
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
┌───────┴───────┐    ┌────────┴────────┐   ┌───────┴───────┐
│VisitorContador│    │VisitorExtremos  │   │VisitorTasa    │
└───────────────┘    └─────────────────┘   └───────────────┘


┌─────────────────────────────────────────────────────────────┐
│                    <<abstract>>                             │
│                     Dinosaurio                              │
├─────────────────────────────────────────────────────────────┤
│ # id: String                                                │
│ # peso: double                                              │
│ # altura: double                                            │
│ # velocidad: double                                         │
│ # region: String                                            │
├─────────────────────────────────────────────────────────────┤
│ + accept(DinosaurioVisitor v): void {abstract}              │
│ + getters...                                                │
└─────────────────────────────────────────────────────────────┘
                              △
                              │ extends
        ┌───────────┬─────────┴─────────┬───────────┐
        │           │                   │           │
┌───────┴───────┐ ┌─┴─────────┐ ┌───────┴───┐ ┌─────┴─────────┐
│ Tiranosaurio  │ │Triceratops│ │Velociraptor│ │ Brachiosaurus │
├───────────────┤ ├───────────┤ ├───────────┤ ├───────────────┤
│- cicatrices   │ │- planta   │ │- distancia│ │- largoCuello  │
├───────────────┤ ├───────────┤ ├───────────┤ ├───────────────┤
│+ accept(v)    │ │+ accept(v)│ │+ accept(v)│ │+ accept(v)    │
└───────────────┘ └───────────┘ └───────────┘ └───────────────┘


┌─────────────────────────────────────────────────────────────┐
│                     SistemaImpl                             │
│                    <<singleton>>                            │
├─────────────────────────────────────────────────────────────┤
│ - instance: SistemaImpl {static}                            │
│ - dinosaurios: ArrayList<Dinosaurio>                        │
├─────────────────────────────────────────────────────────────┤
│ + getInstance(): SistemaImpl {static}                       │
│ + cargarDatos(String archivo): void                         │
│ + aplicarVisitor(DinosaurioVisitor v): void                 │
└─────────────────────────────────────────────────────────────┘
```

---

## Checklist Pre-Examen

### Conceptos que DEBES saber hacer dormido:
- [ ] Crear clase abstracta con método abstracto
- [ ] Crear subclases que implementen el método abstracto
- [ ] Implementar método `accept(Visitor v)` que llama `v.visit(this)`
- [ ] Crear interface Visitor con `visit()` sobrecargado para cada tipo
- [ ] Implementar Visitor concreto que hace cálculos diferentes por tipo
- [ ] Crear Factory con switch para instanciar según tipo
- [ ] Implementar Singleton con `getInstance()`
- [ ] Leer archivo línea por línea y parsear con `split(",")`
- [ ] Usar ArrayList para almacenar objetos
- [ ] Iterar con for-each sin ciclos anidados

### Para el ruteo:
- [ ] Seguir flujo de ejecución línea por línea
- [ ] Entender qué Factory se instancia según condición
- [ ] Saber qué hace cada Layout de Swing
- [ ] Identificar qué botón tiene el ActionListener

---

## Orden de Estudio Recomendado

```
Semana 1: Nivel 0 (Ruteo) + Nivel 1 (Fundamentos)
Semana 2: Nivel 2 (Polimorfismo) + Nivel 3 (Factory)
Semana 3: Nivel 4 (Strategy) + Nivel 5 (Visitor)
Semana 4: Nivel 6 (Exámenes completos) + Repaso
```

### Tiempo diario sugerido:
- 2-3 ejercicios por día
- 1 ejercicio de ruteo por día
- Revisar soluciones después de intentar

---

## Tips para el Examen

1. **Lee TODO el enunciado 2 veces** antes de empezar
2. **Identifica los patrones requeridos** (Visitor siempre aparece)
3. **Dibuja el diagrama de clases PRIMERO** (vale 20%)
4. **Empieza por las clases base**, luego subclases
5. **Implementa Factory** para cargar datos
6. **Implementa Visitors** uno por uno
7. **NO uses ciclos anidados** - usa métodos auxiliares
8. **Prueba cada parte** antes de continuar
9. **Exporta como .zip** al final

---

## Archivos de Ejercicios

```
EjerciciosPractica/
├── INDICE_EJERCICIOS.txt
├── Nivel0_Ruteo/           ← NUEVO: Ejercicios de ruteo
├── Nivel1_Fundamentos/
├── Nivel2_Polimorfismo/
├── Nivel3_Factory/
├── Nivel4_Strategy/
├── Nivel5_Visitor/
└── Nivel6_Examen/
```

---

## Recursos

- Archivos de ejemplo del examen: `fauna.txt`, `titanes.txt`
- Código de referencia en carpeta `PruebaVisitor/`
- Este plan: `PLAN_ESTUDIO_PP2.md`
