package persistencia;
import modelo.Cuenta;
import java.io.*;

public class GestorPersistencia {

    private static final String RUTA = "datos/cuenta.dat";

    // Guarda la cuenta en fichero
    public static void guardarCuenta(Cuenta cuenta) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new
                FileOutputStream(RUTA))) {
            oos.writeObject(cuenta);
        } catch (IOException e) {
            System.out.println("Error al guardar la cuenta: " + e.getMessage());
        }
    }

    // Carga la cuenta desde fichero
    public static Cuenta cargarCuenta() {
        File archivo = new File(RUTA);
        if (!archivo.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new
                FileInputStream(RUTA))) {
            return (Cuenta) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar la cuenta: " + e.getMessage());
            return null;
        }
    }
}