package persistencia;
import modelo.Cuenta;
import modelo.Movimiento;
import java.io.FileWriter;
import java.io.IOException;

public class ExportadorJSON {

    public static void exportar(Cuenta cuenta, String nombreArchivo)
    {
        // Capta los datos introducidos y los exporta a un archivo JSON
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write("{\n");
            writer.write("  \"cliente\": \"" + cuenta.getCliente().getNombre() + "\",\n");
            writer.write("  \"dni\": \"" + cuenta.getCliente().getDni() + "\",\n");
            writer.write("  \"fechaCreacion\": \"" + cuenta.getFechaCreacion() + "\",\n");
            writer.write("  \"saldo\": " + cuenta.getSaldo() + ",\n");
            writer.write("  \"movimientos\": [\n");

            var movimientos = cuenta.getMovimientos();

            for (int i = 0; i < movimientos.size(); i++) {
                Movimiento m = movimientos.get(i);
                writer.write("    {\n");
                writer.write("      \"tipo\": \"" + m.getTipo() + "\",\n");
                writer.write("      \"importe\": " + m.getImporte() + ",\n");
                writer.write("      \"fecha\": \"" + m.getFecha() + "\"\n");
                writer.write("    }");
                if (i < movimientos.size() - 1) writer.write(",");
                writer.write("\n");
            }

            writer.write("  ]\n");
            writer.write("}\n");
            System.out.println("JSON exportado: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al exportar JSON: " + e.getMessage());
        }
    }
}
