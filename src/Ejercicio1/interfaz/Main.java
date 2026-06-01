package Ejercicio1.interfaz;
import Ejercicio1.negocio.*;

/*
 * Ejercicio 1
 * Fuente: PROGRAMACIÓN DE OBJETOS ORIENTADA A JAVA - HERNÁNDEZ, M. Y BAQUERO, L.
 * Enunciado: Crear el diagrama de clase para los siguientes requerimientos: Implementar la clase base denominada Animal, con sus atributos y métodos particulares, por ejemplo, nombre. Crear clases heredadas de Animal, como, por ejemplo: Mamíferos, Reptiles, entre otras. Crear subclases de las creadas anteriormente, como Perro, León, Delfín.
 */
public class Main {
    public static void main(String[] args) {
        Perro miPerro = new Perro("Max");
        Leon miLeon = new Leon("Simba");
    }

}