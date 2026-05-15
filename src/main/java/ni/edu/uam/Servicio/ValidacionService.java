package ni.edu.uam.Servicio;

public class ValidacionService {

    public static boolean validarMonto(double monto) {

        return monto > 0;
    }

    public static boolean validarEmail(String email) {

        return email.contains("@");
    }
}