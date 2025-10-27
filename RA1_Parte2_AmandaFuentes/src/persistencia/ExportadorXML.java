package persistencia;
import modelo.Cuenta;
import modelo.Movimiento;
import java.io.FileWriter;
import java.io.IOException;

public class ExportadorXML {

    public static void exportar(Cuenta cuenta, String nombreArchivo)
    {
        // Capta los datos introducidos y los exporta a un archivo XML
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write("<?xml version=\"1.0\"encoding=\"UTF-8\"?>\n");
            writer.write("<cuenta>\n");
            writer.write("  <cliente nombre=\"" + cuenta.getCliente().getNombre() + "\" dni=\"" + cuenta.getCliente().getDni() + "\" />\n");
            writer.write("  <fechaCreacion>" + cuenta.getFechaCreacion() + "</fechaCreacion>\n");
            writer.write("  <saldo>" + cuenta.getSaldo() + "</saldo>\n");
            writer.write("  <movimientos>\n");

            for (Movimiento m : cuenta.getMovimientos()) {
                writer.write("    <movimiento tipo=\"" + m.getTipo() + "\">\n");
                writer.write("      <importe>" + m.getImporte() + "</importe>\n");
                writer.write("      <fecha>" + m.getFecha() + "</fecha>\n");
                writer.write("    </movimiento>\n");
            }

            // Mensaje en consola después de exportar los datos
            writer.write("  </movimientos>\n");
            writer.write("</cuenta>\n");
            System.out.println("XML exportado: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al exportar XML: " + e.getMessage());
        }
    }
}