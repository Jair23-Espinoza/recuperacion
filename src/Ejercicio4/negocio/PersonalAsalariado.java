package Ejercicio4.negocio;

public class PersonalAsalariado extends MiembroUniversidad {
    protected double sueldo;

    public PersonalAsalariado(String id, String nom, String ape, String gen, int edad, double sueldo) {
        super(id, nom, ape, gen, edad);
        this.sueldo = sueldo;
    }
}