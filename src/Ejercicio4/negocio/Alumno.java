package Ejercicio4.negocio;

public class Alumno extends MiembroUniversidad {
    private int semestre;

    public Alumno(String id, String nom, String ape, String gen, int edad, int semestre) {
        super(id, nom, ape, gen, edad);
        this.semestre = semestre;
    }

    public String toString() {
        return super.toString() + " | Semestre: " + semestre;
    }
}