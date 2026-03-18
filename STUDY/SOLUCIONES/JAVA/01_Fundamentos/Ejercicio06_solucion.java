/*
 * ========================================
 * EJERCICIO 6: switch/case
 * DIFICULTAD: (Basico)
 * ========================================
 *
 * OBJETIVO:
 * Aprender a usar switch/case como alternativa a multiples if/else.
 *
 * INSTRUCCIONES:
 * 1. Declara una variable int diaSemana = 3
 * 2. Usa switch para imprimir el nombre del dia (1=Lunes, 2=Martes, etc.)
 * 3. Agrega un default para valores invalidos
 * 4. Determina si es dia laboral o fin de semana
 *
 * SALIDA ESPERADA:
 * Dia numero: 3
 * Nombre: Miercoles
 * Tipo: Dia laboral
 */

public class Ejercicio06_solucion {
    public static void main(String[] args) {
        int diaSemana = 3;
        String nombreDia;
        String tipoDia;

        // switch para obtener el nombre del dia
        switch (diaSemana) {
            case 1: nombreDia = "Lunes"; break;
            case 2: nombreDia = "Martes"; break;
            case 3: nombreDia = "Miercoles"; break;
            case 4: nombreDia = "Jueves"; break;
            case 5: nombreDia = "Viernes"; break;
            case 6: nombreDia = "Sabado"; break;
            case 7: nombreDia = "Domingo"; break;
            default: nombreDia = "Invalido"; break;
        }

        // Determinar tipo de dia
        switch (diaSemana) {
            case 6:
            case 7:
                tipoDia = "Fin de semana";
                break;
            default:
                tipoDia = "Dia laboral";
                break;
        }

        // Imprimir resultados
        System.out.println("Dia numero: " + diaSemana);
        System.out.println("Nombre: " + nombreDia);
        System.out.println("Tipo: " + tipoDia);
    }
}

/*
 * NOTAS:
 * - Cada case DEBE terminar con break, o seguira ejecutando el siguiente case (fall-through)
 * - default se ejecuta cuando ningun case coincide
 * - Se pueden agrupar cases (6 y 7 comparten el mismo bloque)
 * - switch funciona con int, char, String y enums (no con double ni boolean)
 */
