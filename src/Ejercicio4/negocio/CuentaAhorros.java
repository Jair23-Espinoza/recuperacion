package Ejercicio4.negocio;

public class CuentaAhorros extends Cuenta {
    private double porcentajeInteresMensual;

    public CuentaAhorros(int numeroCuenta, String nombreCliente, double saldo, double porcentajeInteresMensual) {
        super(numeroCuenta, nombreCliente, saldo);
        this.porcentajeInteresMensual = porcentajeInteresMensual;
    }

    public void depositarIntereses() {
        double interes = saldo * (porcentajeInteresMensual / 100);
        depositar(interes);
    }

    @Override
    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
        }
    }
}