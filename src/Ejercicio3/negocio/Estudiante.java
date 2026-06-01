package Ejercicio3.negocio;

public class Estudiante extends Persona {
    private int semestre;
    private String carrera;

    public Estudiante(String nombre, String apellido, int edad, int semestre, String carrera) {
        super(nombre, apellido, edad);
        this.semestre = semestre;
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public String toString() {
        return super.toString() + ", Semestre: " + semestre + ", Carrera: " + carrera;
    }
}