package ni.edu.uam.Modelos;

import java.util.ArrayList;

public class Cliente {

    private int id;
    private String nombre;
    private String email;
    private ArrayList<CuentaBancaria> listaCuentas;



    public Cliente(int id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.listaCuentas = new ArrayList<>();
    }

    public void agregarCuenta(CuentaBancaria cuenta) {
        listaCuentas.add(cuenta);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<CuentaBancaria> getListaCuentas() {
        return listaCuentas;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}