package ni.edu.uam;

import ni.edu.uam.Modelos.*;
import ni.edu.uam.Servicio.*;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        BancoService bancoService =
                new BancoService();
        int id = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Ingrese ID del cliente:"
                )
        );
        String nombre =
                JOptionPane.showInputDialog(
                        "Ingrese nombre del cliente:"
                );
        String email =
                JOptionPane.showInputDialog(
                        "Ingrese email del cliente:"
                );
        String tipoCuenta =
                JOptionPane.showInputDialog(
                        "Ingrese tipo de cuenta:"
                );
        Cliente cliente =
                new Cliente(
                        id,
                        nombre,
                        email
                );
        CuentaBancaria cuenta =
                bancoService.abrirCuenta(
                        cliente,
                        tipoCuenta,
                        0
                );
        JOptionPane.showMessageDialog(
                null,
                "Cuenta creada exitosamente.\n\n"
                        + "Número de cuenta: "
                        + cuenta.getNumeroCuenta()
        );
        int opcion = 0;
        while (opcion != 5) {
            try {
                opcion = Integer.parseInt(

                        JOptionPane.showInputDialog(
                                """
                                ===== SISTEMA BANCARIO =====
                                
                                1. Depositar
                                2. Retirar
                                3. Transferir
                                4. Ver saldo
                                5. Salir
                                
                                Seleccione una opción:
                                """
                        )
                );
                switch (opcion) {
                    case 1:
                        double deposito =
                                Double.parseDouble(
                                        JOptionPane.showInputDialog(
                                                "Ingrese monto:"
                                        )
                                );
                        cuenta.depositar(deposito);
                        JOptionPane.showMessageDialog(
                                null,
                                "Depósito realizado."
                        );
                        break;
                    case 2:
                        double retiro =
                                Double.parseDouble(
                                        JOptionPane.showInputDialog(
                                                "Ingrese monto:"
                                        )
                                );
                        boolean retiroExitoso =
                                cuenta.retirar(retiro);
                        if (retiroExitoso) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Retiro exitoso."
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Fondos insuficientes."
                            );
                        }
                        break;
                    case 3:

                        String cuentaDestinoNumero =
                                JOptionPane.showInputDialog(
                                        "Ingrese número de cuenta destino:"
                                );

                        String nombreDestino =
                                JOptionPane.showInputDialog(
                                        "Ingrese nombre del destinatario:"
                                );

                        double montoTransferencia =
                                Double.parseDouble(
                                        JOptionPane.showInputDialog(
                                                "Ingrese monto a transferir:"
                                        )
                                );

                        Cliente clienteDestino =
                                new Cliente(
                                        999,
                                        nombreDestino,
                                        "destino@gmail.com"
                                );

                        CuentaBancaria cuentaDestino =
                                new CuentaBancaria(
                                        cuentaDestinoNumero,
                                        "Corriente",
                                        clienteDestino,
                                        0
                                );

                        boolean transferenciaExitosa =
                                bancoService.transferir(
                                        cuenta,
                                        cuentaDestino,
                                        montoTransferencia
                                );

                        if (transferenciaExitosa) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    """
                                    Transferencia realizada exitosamente.
                                    
                                    Destinatario: """
                                            + nombreDestino
                                            + "\nCuenta destino: "
                                            + cuentaDestinoNumero
                                            + "\nMonto transferido: $"
                                            + montoTransferencia
                            );

                        } else {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Fondos insuficientes para realizar la transferencia."
                            );
                        }

                        break;
                    case 4:
                        String info =
                                """
                                 DATOS DE CUENTA 
                                
                                Cliente: """ + cliente.getNombre()
                                        + "\nCuenta: "
                                        + cuenta.getNumeroCuenta()
                                        + "\nTipo: "
                                        + cuenta.getTipoCuenta()
                                        + "\nSaldo: $"
                                        + cuenta.getSaldo();
                        JOptionPane.showMessageDialog(
                                null,
                                info
                        );
                        break;
                    case 5:
                        JOptionPane.showMessageDialog(
                                null,
                                "Gracias por usar el sistema."
                        );
                        break;
                    default:
                        JOptionPane.showMessageDialog(
                                null,
                                "Opción inválida."
                        );
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Debe ingresar números válidos."
                );
            }
        }
    }
}