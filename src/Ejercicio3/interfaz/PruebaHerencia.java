package Ejercicio3.interfaz;

import Ejercicio3.negocio.*;

/*
 * Ejercicio 3
 * Fuente: PROGRAMACIÓN DE OBJETOS ORIENTADA A JAVA - HERNÁNDEZ, M. Y BAQUERO, L.
 * Enunciado: Codificar en Java a partir del siguiente diagrama de clases: Superclase Persona con nombre, apellido y edad. Subclase Estudiante con semestre y carrera. Ambas con constructores, getters y toString.
 */
public class PruebaHerencia {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Carlos", "Gomez", 21, 4, "Ingeniería");
        System.out.println(e.toString());
    }
}