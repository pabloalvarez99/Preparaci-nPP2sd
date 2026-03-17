# Hoja de ejercicios POO PP2

## Introduccion
Esta hoja consolida los ejercicios numerados E01 a E110 que se alinean con los patrones y restricciones que aparecen en las pruebas (Visitor, Strategy, Factory, Singleton, sistema/App separado, sin ciclos anidados, GUI ligera, menu, validaciones y diagramas). Cada ejercicio se puede marcar como hecho y abordarlo en el orden que prefieras.

## Conceptos clave
- Visitor: aceptadores en la jerarquia de dominio y visitors concretos para estadisticas, maximos y ganancias.
- Strategy: interface de comportamiento para consumo, ataques o validaciones, con implementaciones intercambiables.
- Factory: construye subclases segun codigo de archivo, mantiene el nuevo tipo separado del sistema principal.
- Singleton: SistemaImpl como acceso global con estado controlado.
- Arquitectura App -> Sistema -> SistemaImpl: la App hace IO y delega en el Sistema.
- Lectura de archivos TXT/CSV, parseo, manejadores de errores y validaciones de formato.
- Restriccion: ningun ciclo anidado; usar funciones auxiliares y colecciones planas.
- GUI sencilla (JFrame, botones, listeners) para ejercicios de ruteo y bonus.

### Nivel 1 (Fundamentos y arquitectura)
- `E01 [Encapsulacion]` Modela Direccion (calle, numero, comuna) y un `toString()` formateado con atributos privados.
- `E02 [Comportamiento]` Modela Record de victorias/derrotas con `registrarVictoria` y `registrarDerrota` sin exponer datos internos.
- `E03 [Sistema]` Crea `Sistema` (interfaz) y `SistemaImpl` con una lista de strings y metodos `agregar`/`listar`; `App` solo hace IO.
- `E04 [Herencia]` Crea `Vehiculo` abstracto con VIN/marca/modelo/eficiencia y subclases `Auto`, `SUV`, `Camioneta` plus metodo abstracto `categoria()`.
- `E05 [Polimorfismo]` En `SistemaImpl` almacena `ArrayList<Vehiculo>` y muestra todos sin usar `instanceof`.
- `E06 [Metodos auxiliares]` Reescribe E05 para evitar ciclos dentro de ciclos, extrayendo funciones pequeñas.
- `E07 [Javadoc]` Documenta contratos para `Sistema.agregarVehiculo(...)` y `Sistema.mostrar()`.
- `E08 [Diagrama]` Dibuja el diagrama de clases de `App`, `Sistema` y `SistemaImpl` incluyendo relaciones importantes.
- `E09 [Ruteo basico]` Rutea una pieza de codigo con `super()` y `override`, describiendo orden de constructores y metodos.
- `E10 [Refactor]` Refactoriza clase anemica que expone todo con getters a una version con encapsulacion real y metodos de dominio.

### Nivel 2 (Herencia, lista unica y estadisticas)
- `E11 [Lista unica]` Modela `Dinosaurio` abstracto y sus subclases, guardalos en una sola lista y ofrece busqueda por ID.
- `E12 [Extremos]` Usa la lista para encontrar el dinosaurio mas pesado, mas alto y mas veloz sin usar Visitor todavia.
- `E13 [Conteo]` Cuenta cuantos dinosaurios hay por hemisferio y especie usando la lista unica.
- `E14 [Formulas por subtipo]` Implementa `tasaAdaptacion()` con reglas diferentes segun la subclase.
- `E15 [Sin getters masivos]` Replantea E14 para que cada calculo use metodos de dominio minimalistas, no getters generales.
- `E16 [Menu]` Implementa un menu de consola (resumen jugador, resumen partidas, salir) donde `App` se limita a preguntar y `Sistema` hace el trabajo.
- `E17 [Formato variable]` Maneja registros con atributos extras segun personaje usando herencia y parseo condicional.
- `E18 [Validacion]` Valida lineas con campos faltantes o extras sin que el programa se caiga.
- `E19 [Sin ciclos anidados]` Reestructura los calculos para que ningun metodo tenga ciclos enlazados; usa funciones de ayuda.
- `E20 [Diagrama]` Dibuja el diagrama de clases del problema de partidas (jugador, personaje, sistema, app).

### Nivel 3 (Factory y separacion de IO)
- `E21 [Factory]` Implementa `VehiculoFactory` que construye `Auto`, `SUV` o `Camioneta` segun el codigo recibido.
- `E22 [Parseo variable]` Lee un archivo con `N`, `N` vehiculos y luego registros de usos con distancias variables, asegurando que se sumen todas.
- `E23 [Helper]` Crea `sumarDistancias` para evitar meter un ciclo dentro del ciclo principal.
- `E24 [Factory]` Crea `DinoFactory` que genera instancias desde `fauna.txt`.
- `E25 [Separacion IO]` Mantiene en `App` la lectura del archivo y pasa datos tokenizados a `Sistema` para que aplique la logica.
- `E26 [Factory]` Haz `PropFactory` para los cinco tipos de propiedad con 1 o 2 atributos diferenciales.
- `E27 [Reglas]` Deriva el piso de un departamento (p. ej. `PXX`) y aplica esa regla en los calculos.
- `E28 [Redondeo]` Redondea los resultados finales a la unidad solo al final del calculo.
- `E29 [Diagrama]` Dibuja el diagrama de clases que cruza propiedades, factory y sistema.
- `E30 [Ruteo]` Describe, paso a paso, como se crean las instancias para cinco lineas de entrada y que clases se invocan.

### Nivel 4 (Strategy y configuraciones dinamicas)
- `E31 [Strategy]` Define `ModoConduccion` con `consumoLitros` y crea Eco/Normal/Sport segun las reglas del enunciado.
- `E32 [Runtime]` En `Vehiculo.registrarConsumo` la estrategia cambia segun el modo recibido en tiempo de ejecucion.
- `E33 [Singleton opcional]` Vuelve Eco/Normal/Sport en singletons para no recrear objetos por cada registro.
- `E34 [Strategy]` Para el combate, modela `ModoAtaque` que transforma el dano base.
- `E35 [Costo de cambio]` Cada cambio de modo gasta resistencia; encapsula esa regla en `Sistema`.
- `E36 [Evitar switch grande]` Reemplaza el `switch` por un factory o mapa de estrategias.
- `E37 [Javadoc]` Documenta `ModoConduccion.consumoLitros` y `Vehiculo.registrarConsumo`.
- `E38 [Diagrama]` Dibuja el diagrama donde la jerarquia de vehiculos apunta a Strategy.
- `E39 [Refactor]` Refactoriza consumo repetido en subclases hacia una sola ruta en el supertipo.
- `E40 [Ruteo]` Rutea un escenario donde una referencia `Strategy` apunta a distintas implementaciones segun el modo.

### Nivel 5 (Visitor y estadisticas completas)
- `E41 [Visitor base]` Agrega `accept(Visitor)` en la jerarquia de dinosaurios y un `Visitor` con `visit(Tipo)`.
- `E42 [Visitor conteo]` Visitor que cuenta por hemisferio y especie.
- `E43 [Visitor extremos]` Visitor que encuentra el dinosaurio mas pesado, mas alto y mas veloz en una pasada.
- `E44 [Visitor formula]` Visitor que calcula la mayor tasa adaptacion con distintas formulas segun la especie.
- `E45 [Visitor vehiculos]` Visitor que halla el mayor consumidor por categoria (Auto, SUV, Camioneta).
- `E46 [Visitor ingresos]` Visitor que suma ingresos con y sin administracion para cada tipo de propiedad.
- `E47 [Estado del visitor]` Asegura que cada visitor nuevo o `reset()` limpia su estado antes de otra ejecucion.
- `E48 [Composicion]` Permite ejecutar varios visitors sobre la misma lista y consolidar sus resultados en el sistema.
- `E49 [Sin instanceof]` Solucion completa sin usar `instanceof` ni switches extensos; solo `accept/visit`.
- `E50 [Diagrama]` Diagrama completo de Visitor (interfaces, jerarquia, visitors concretos y sistema).

### Nivel 6 (Ejercicios tipo examen)
- `E51 [Tipo examen]` "Nuevo Planeta": lee `fauna.txt`, devuelve conteos, extremos y mayor tasa; incluye diagrama.
- `E52 [Tipo examen]` "Rent a Car": lee `fleet.txt`, calcula kilometraje y consumo, determina mayor consumidor por categoria; exige Strategy + Visitor y Factory/Singleton; opcional GUI.
- `E53 [Tipo examen]` "Property Boss": calcule ingresos por tipo con visitor y redondeo.
- `E54 [Tipo examen]` "Hotel EIC": lee `config.txt`, asigna pasajeros con reglas PREMIUM/NORMAL y lista de espera; usa Singleton + Factory y javadoc, sin getters globales.
- `E55 [Integracion]` Menu que permite correr cualquiera de los cuatro ejercicios anteriores sin mezclar modelos.
- `E56 [Sin ciclos anidados]` Refactoriza E52 o E54 para eliminar ciclos anidados usando helpers.
- `E57 [GUI bonus]` Interfaz Swing simple con botones "Cargar archivo" y "Procesar visitor" que despliega resultados.
- `E58 [Ruteo Swing]` Describe el layout resultante, que boton muestra mensaje y que ocurre al presionar la "X".
- `E59 [Ruteo Visitor]` Describe el orden de llamadas `accept/visit` y la salida esperada para una lista polimorfica.
- `E60 [Ruteo Singleton/Factory]` Muestra cuantas instancias reales se crean y que imprime el sistema al llamar al singleton y a la factory.

### Nivel 7 (Filtrado, validacion y reportes)
- `E81 [Filtrado]` Dado un archivo de vehiculos, filtra por eficiencia minima usando un `Predicate` y sin ciclos anidados.
- `E82 [Validacion]` Implementa un metodo que asegura que cada linea de `fauna.txt` tiene la cantidad correcta de campos y lanza `IllegalArgumentException` si no.
- `E83 [Helper]` Transforma cada linea en un `Map<String,String>` antes de enviarla al sistema para que la logica de parseo quede fuera del dominio.
- `E84 [Reporte]` Devuelve un reporte ordenado por consumo decreciente usando `Comparator` mientras ocultas las listas internas.
- `E85 [Visitor tabla]` Visitor que crea una tabla `String[][]` con columnas "tipo" y "valor" y la app la imprime.
- `E86 [Menor consumo]` Agrega un metodo que devuelve el vehiculo con menor consumo por categoria usando un visitor minimalista.

### Nivel 8 (Configuracion, estado y GUI)
- `E87 [Config]` Implementa un `ConfigLoader` que lee precio, modo por defecto y lista de invitados y los inyecta al sistema antes del calculo.
- `E88 [Activo]` Agrega un booleano `activo` a cada entidad y un visitor que recalcula las estadisticas solo con activos. Las demas quedan en lista de espera.
- `E89 [GUI ligera]` Crea un `JFrame` con botones "Cargar archivo", "Procesar visitor" y un `JTextArea`; documenta el layout y cada listener.
- `E90 [Ciclo boton]` Describe con detalle el ciclo de vida de un boton Swing que dispara un visitor sobre la lista.
- `E91 [Mini Property Boss]` Lee lineas `tipo,avaluo,extra`, usa factory y visitor para calcular ingresos sin administracion.
- `E92 [Combate rapido]` Simula pelea entre dos luchadores con estrategias normal/rapida; registra dano y actualiza el record con un visitor.

### Nivel 9 (Integracion avanzada y documentacion)
- `E93 [Registro dinamico]` Crea un sistema que expone `ejecutarVisitor(Visitor v)` y `registrarFactory(String tipo, Supplier<Entidad> supplier)`.
- `E94 [Prueba de integracion]` Diseña una prueba que verifica que `SistemaImpl` es singleton, que se ejecuta un visitor y que el archivo base se puede cambiar sin recompilar (usa `Properties`).
- `E95 [Validacion por strategy]` Framework donde cada especie de dinosaurio tiene una estrategia de validacion y el sistema elige la adecuada antes de crear el objeto.
- `E96 [Documentacion]` Escribe un markdown que explique como cada patron requerido aporta, incluyendo una tabla con ejemplos de Rent a Car.
- `E97 [Pseudo test]` Genera un `main` con `assert` que comprueba que el visitor "mayor tasa" retorna el dinosaurio esperado.
- `E98 [Checklist]` Lista de verificacion antes de entregar: patrones usados, diagrama adjunto, salida formateada y limites de archivos.
- `E99 [Backup]` Ejercicio que exporta los resultados a un `.txt` desde la `App` (sin GUI).
- `E100 [Modulo explicacion]` Mensajeria en consola sobre por que se eligio determinada estrategia o visitor en un caso concreto.
- `E101 [Eco automatico]` Simula que cuando un vehiculo supera cierto kilometraje la estrategia pasa automaticamente a Eco y registra el cambio.
- `E102 [FabricaDeSistema]` Factory que decide entre varios `SistemaImpl` (dinosaurios o vehiculos) segun el archivo que llega a la App.
- `E103 [Visitor auditor]` Visitor que, ademas de metricas, verifica y comenta que no hay ciclos anidados en los metodos que visita.
- `E104 [ReporteBuilder]` Clase que recibe resultados de varios visitors y arma un string final con titulo, secciones y subtitulos.
- `E105 [Enum]` Enum para modos de manejo y estilos de pelea que valida entradas y evita strings magicos.
- `E106 [Record completo]` Opcion en el menu de la ayudantia POO que muestra el record completo usando un visitor.
- `E107 [Property Boss en vivo]` Version donde el input cambia cada 10 segundos (simulado) y el sistema recalcula el visitor sin crear un nuevo singleton.
- `E108 [Promedio]` Helper para calcular el promedio de una lista de doubles sin `for-each`; usa `Stream.reduce` o recursion.
- `E109 [Estado pelea]` Clase que representa el estado de la pelea con `toString()` y la actualiza cada turno con un visitor (ganador, vida restante).
- `E110 [Pseudo codigo]` Comentarios que describen como interactuan `Sistema`, `Factory` y `Visitor` al procesar un archivo completo.
