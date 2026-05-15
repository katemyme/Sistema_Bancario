package ni.edu.uam.Modelos;

import java.time.LocalDateTime;

public class Transacciones {

    private int idTransaccion;
    private LocalDateTime fecha;
    private double monto;
    private String tipo;

    public Transacciones(int idTransaccion, double monto, String tipo) {

        this.idTransaccion = idTransaccion;
        this.monto = monto;
        this.tipo = tipo;
        this.fecha = LocalDateTime.now();
    }

    public void imprimirRecibo() {

        System.out.println(" RECIBO ");
        System.out.println("ID: " + idTransaccion);
        System.out.println("Fecha: " + fecha);
        System.out.println("Tipo: " + tipo);
        System.out.println("Monto: $" + monto);
    }
}