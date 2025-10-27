package persistencia;
import modelo.Cuenta;
import modelo.Movimiento;
import java.io.FileWriter;
import java.io.IOException;

public class ExportadorCSV {

    public static void exportar(Cuenta cuenta, String nombreArchivo)
    {
        // Capta los datos introducidos y los exporta a un archivo CSV
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write("Movimientos de la cuenta de " + cuenta.getCliente().getNombre() + "\n");
            writer.write("Tipo; Importe; Fecha\n"); // Orden en el que se muestran los datos

            for (Movimiento m : cuenta.getMovimientos()) {
                writer.write(m.getTipo() + ";" + m.getImporte() + ";" + m.getFecha() + "\n");
            }

            writer.write("Saldo actual: " + cuenta.getSaldo() + "€\n");
            System.out.println("CSV exportado: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }
}
