package modelo;
import java.io.Serializable;
import java.util.ArrayList;
import java.time.LocalDate;

public class Cuenta implements Serializable {
    private Cliente cliente;
    private double saldo;
    private ArrayList<Movimiento> movimientos;
    private LocalDate fechaCreacion;

    public Cuenta(Cliente cliente) {
        this.cliente = cliente;
        this.saldo = 0;
        this.movimientos = new ArrayList<>();
        this.fechaCreacion = LocalDate.now();
    }

    public Cliente getCliente() {
        return cliente; }

    public double getSaldo() {
        return saldo; }

    public LocalDate getFechaCreacion() {
        return fechaCreacion; }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos; }

    // Metodo que ingresa dinero en la cuenta
    public void ingresar(double importe) {
        if (importe > 0) { // Solo añade cantidad positiva
            saldo += importe;
            movimientos.add(new Movimiento("Ingreso", importe));
        }
    }

    // Metodo que retira dinero en la cuenta
    public void retirar(double importe) {
        if (importe > 0 && saldo >= importe) { // si el importe es superior a 0 y el saldo es mayor a la cantidad a retirar
            saldo -= importe;
            movimientos.add(new Movimiento("Retirada", importe));
        } else {
            System.out.println("No hay suficiente saldo suficiente para retirar " + importe + " €.");

        }
    }

    // Metodo que muestra los movimientos de la cuenta bancaria
    public void mostrarMovimientos() {
        System.out.println("Movimientos de la cuenta de" + cliente.getNombre() + ":");
        for (Movimiento m : movimientos) {
            System.out.println("  - " + m);
        }
    }
}
