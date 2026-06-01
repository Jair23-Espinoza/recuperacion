package Ejercicio2.negocio;

public class Impresora {
    protected String marca;
    protected String referencia;
    protected int velocidad;
    protected double precio;
    protected String resolucion;

    public Impresora(String marca, String referencia, int velocidad, double precio, String resolucion) {
        this.marca = marca;
        this.referencia = referencia;
        this.velocidad = velocidad;
        this.precio = precio;
        this.resolucion = resolucion;
    }

    public void imprimir() {
        System.out.println("Imprimiendo documento...");
    }

    public void alimentarPapel() {
        System.out.println("Alimentando papel en la bandeja...");
    }
}

