package Ejercicio2.interfaz;
import Ejercicio2.negocio.*;

/*
 * Ejercicio 2
 * Fuente: PROGRAMACIÓN DE OBJETOS ORIENTADA A JAVA - HERNÁNDEZ, M. Y BAQUERO, L.
 * Enunciado: Crear el diagrama de clase para el siguiente requerimiento: Las impresoras láser, de burbuja, 3D y de matriz de punto son subclases de la superclase Impresora. Los atributos generales de una impresora son la marca, la referencia, la velocidad, el precio y la resolución, mientras que sus operaciones son imprimir y forma de alimentar el papel.
 */
public class Main{
    public static void main(String[] args) {
        ImpresoraLaser imp = new ImpresoraLaser("HP", "L-200", 30, 250.00, "1200dpi");
        imp.imprimir();
    }
}
