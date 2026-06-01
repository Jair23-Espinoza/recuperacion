package Ejercicio4.negocio;

public class CuentaCorriente extends Cuenta {
    public CuentaCorriente(int numeroCuenta, String nombreCliente, double saldo) {
        super(numeroCuenta, nombreCliente, saldo);
    }

    @Override
    public void retirar(double monto) {
        double totalRetiro = monto + (monto * 0.004);
        if (saldo >= totalRetiro) {
            saldo -= totalRetiro;
        } else if ((saldo + 300000) >= totalRetiro) {
            saldo -= totalRetiro;
        }
    }
}