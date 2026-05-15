package ni.edu.uam.Servicio;

import ni.edu.uam.Modelos.*;

public class BancoService {

    public CuentaBancaria abrirCuenta(Cliente cliente,
                                      String tipoCuenta,
                                      double depositoInicial) {

        String numeroCuenta =
                "CUENTA-" + System.currentTimeMillis();

        CuentaBancaria cuenta =
                new CuentaBancaria(
                        numeroCuenta,
                        tipoCuenta,
                        cliente,
                        depositoInicial
                );

        cliente.agregarCuenta(cuenta);

        return cuenta;
    }

    public boolean transferir(CuentaBancaria origen,
                              CuentaBancaria destino,
                              double monto) {

        boolean retiroExitoso =
                origen.retirar(monto);

        if (retiroExitoso) {

            destino.depositar(monto);

            Transacciones transaccion =
                    new Transacciones(
                            1,
                            monto,
                            "TRANSFERENCIA"
                    );

            transaccion.imprimirRecibo();

            return true;
        }

        return false;
    }
}