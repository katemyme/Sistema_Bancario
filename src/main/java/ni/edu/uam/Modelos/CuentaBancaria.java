package ni.edu.uam.Modelos;

public class CuentaBancaria {

    private String numeroCuenta;
    private double saldo;
    private String tipoCuenta;
    private Cliente titular;

    public CuentaBancaria(String numeroCuenta,
                          String tipoCuenta,
                          Cliente titular,
                          double saldoInicial) {

        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {

        if (monto > 0) {

            saldo += monto;

        } else {

            System.out.println("Monto inválido.");
        }
    }

    public boolean retirar(double monto) {

        if (monto <= 0) {

            return false;
        }

        if (monto > saldo) {

            return false;
        }

        saldo -= monto;

        return true;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public Cliente getTitular() {
        return titular;
    }
}