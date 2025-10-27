package modelo;
import java.io.Serializable;
import java.time.LocalDate;

public class Movimiento implements Serializable {
    private String tipo; // "Ingreso" o "Retirada"
    private double importe;
    private LocalDate fecha;

    public Movimiento(String tipo, double importe) {
        this.tipo = tipo;
        this.importe = importe;
        this.fecha = LocalDate.now();
    }

    public String getTipo() { return tipo; }
    public double getImporte() { return importe; }
    public LocalDate getFecha() { return fecha; }

    @Override
    public String toString() {
        return tipo + " | " + importe + " € | " + fecha;
    }
}
