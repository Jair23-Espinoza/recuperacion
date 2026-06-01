package Ejercicio4.negocio;

public class Cuenta {
    protected int numeroCuenta;
    protected String nombreCliente;
    protected double saldo;

    public Cuenta(int numeroCuenta, String nombreCliente, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.nombreCliente = nombreCliente;
        this.saldo = saldo;
    }

    public void consultarDatos() {
        System.out.println("Cuenta: " + numeroCuenta + " | Cliente: " + nombreCliente + " | Saldo: " + saldo);
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public void retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
        }
    }
}