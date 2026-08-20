package Nivel1_Fundamentos;

/**
 * ============================================
 * EJERCICIO 01: CLASE PERSONA
 * ============================================
 *
 * OBJETIVO: Practicar encapsulación básica, constructores y métodos.
 *
 * INSTRUCCIONES:
 * 1. Crear la clase Persona con los siguientes atributos PRIVADOS:
 *    - nombre (String)
 *    - apellido (String)
 *    - edad (int)
 *    - dni (String)
 *
 * 2. Implementar:
 *    - Constructor vacío
 *    - Constructor con todos los parámetros
 *    - Getters y Setters para todos los atributos
 *    - Método toString() que retorne: "Persona [nombre=X, apellido=Y, edad=Z, dni=W]"
 *    - Método esAdulto() que retorne true si edad >= 18
 *    - Método getNombreCompleto() que retorne "nombre apellido"
 *
 * 3. En el main:
 *    - Crear 3 personas con diferentes datos
 *    - Imprimir cada persona usando toString()
 *    - Verificar si cada persona es adulta
 *
 * SALIDA ESPERADA:
 * Persona [nombre=Juan, apellido=Pérez, edad=25, dni=12345678]
 * Juan Pérez es adulto: true
 * Persona [nombre=María, apellido=García, edad=16, dni=87654321]
 * María García es adulto: false
 * ...
 */

public class Ejercicio01_Persona{
    public static void main(String[] args){
        System.out.println("Hola");
    }
    public class Persona {
    // Atributos
    private String nombre;
    private String apellido;
    private int edad;
    private String dni;
    // Constructor vacio
    public Persona(){}
    // Constructor con parametros
    public Persona(String nombre, String apellido, int edad, String dni){
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.dni = dni;
    }
    // Getters y Setters
    public String getNombre(){return nombre;}
    public String getApellido(){return apellido;}
    public int getEdad(){return edad;}
    public String getDni(){return dni;}
    public void setNombre(String nombre){this.nombre = nombre;}
    public void setApellido(String apellido){this.apellido = apellido;}
    public void setEdad(int Edad){this.edad = edad;}
    public void setDni(String dni){this.dni = dni;}
    // Retorn string con todos los datos
    public String toString() {
        return "Persona [nombre=" + nombre + ", apellido=" + apellido + ",edad=" + edad + ", dni:" + dni + "]";
        }
    }
    // Retorn boolean si es adulto
    public boolean esAdulto() {
        if (edad>=18){
            return true;
        }
        return false;
    }
    // Retorna string nombre + apellido
    public String getNombreCompleto() {
        return nombre + apellido;
    }
}

