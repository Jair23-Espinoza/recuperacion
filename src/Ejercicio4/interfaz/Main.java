package Ejercicio4.interfaz;

import Ejercicio4.negocio.*;

/*
 * Ejercicio 4
 * Fuente: PROGRAMACIÓN DE OBJETOS ORIENTADA A JAVA - HERNÁNDEZ, M. Y BAQUERO, L.
 * Enunciado 4a: En la universidad El Templo del Saber existen estudiantes, docentes, directivos, personal de mantenimiento; todos estos tienen propiedades comunes (identificación, nombre, apellidos, género, edad). Estudiantes tienen semestre. Docentes, directivos y personal tienen sueldo.
 * Enunciado 4b: El banco El Ahorrador Feliz controla cuentas de clientes en dos: ahorros y corriente. Cuentas tienen número, nombre y saldo. Operaciones: consultar, depositar y retirar. Ahorros tienen interés mensual, se depositan intereses, retiro <= saldo. Corriente tienen cobro 4x1000 por transacción, se sobregira hasta 300000.
 */
public class Main {
    public static void main(String[] args) {
        Alumno al = new Alumno("1712", "Luis", "Mendoza", "M", 20, 4);
        System.out.println(al.toString());

        CuentaAhorros ca = new CuentaAhorros(101, "Luis Mendoza", 1000.0, 2.5);
        ca.depositarIntereses();
        ca.consultarDatos();
    }
}