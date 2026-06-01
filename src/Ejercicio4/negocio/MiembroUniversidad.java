package Ejercicio4.negocio;

public class MiembroUniversidad {
    protected String identificacion;
    protected String nombre;
    protected String apellidos;
    protected String genero;
    protected int edad;

    public MiembroUniversidad(String id, String nom, String ape, String gen, int edad) {
        this.identificacion = id;
        this.nombre = nom;
        this.apellidos = ape;
        this.genero = gen;
        this.edad = edad;
    }

    public String toString() {
        return "ID: " + identificacion + " | Nombre: " + nombre + " " + apellidos + " | Género: " + genero + " | Edad: " + edad;
    }
}