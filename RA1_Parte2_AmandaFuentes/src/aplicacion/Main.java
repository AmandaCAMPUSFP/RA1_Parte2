package aplicacion;
import modelo.Cuenta;
import modelo.Cliente;
import persistencia.*;
import java.util.Scanner;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creamos las carpetas si no existen
        new File("datos").mkdirs();
        new File("exportaciones").mkdirs();

        Cuenta cuenta = GestorPersistencia.cargarCuenta();

        if (cuenta == null) {
            System.out.print("¿No tienes cuenta? Si es así, introduce tu nombre a continuación: ");
            String nombre = sc.nextLine();
            System.out.print("Introduce tu DNI, debe contener únicamente 8 números y una letra: ");
            String dni = sc.nextLine();
            cuenta = new Cuenta(new Cliente(nombre, dni));
        }

        // Menu de opciones con switch
        int opcion;
        do {
            System.out.println("\n=== SELECCIONA EL NÚMERO CORRESPONDIENTE A LO QUE QUIERAS CONSULTAR ===");
            System.out.println("1. Ingresar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Mostrar movimientos");
            System.out.println("5. Exportar datos a CSV");
            System.out.println("6. Exportar datos a JSON");
            System.out.println("7. Exportar datos a XML");
            System.out.println("0. Salir de la aplicación");
            System.out.print("¿Qué quieres hacer?: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("¿Cuánto dinero quieres ingresar?: ");
                    double cantidad = sc.nextDouble();
                    cuenta.ingresar(cantidad);
                }
                case 2 -> {
                    System.out.print("¿Cuánto dinero quieres retirar?: ");
                    double cantidad = sc.nextDouble();
                    cuenta.retirar(cantidad);
                }
                case 3 -> System.out.println("El saldo actual es de : " + cuenta.getSaldo() + " €");
                case 4 -> cuenta.mostrarMovimientos();
                case 5 -> ExportadorCSV.exportar(cuenta, "exportaciones/movimientos.csv");
                case 6 -> ExportadorJSON.exportar(cuenta, "exportaciones/movimientos.json");
                case 7 -> ExportadorXML.exportar(cuenta, "exportaciones/movimientos.xml");
                case 0 -> System.out.println("Saliendo... ¡Gracias por utilizar nuestros servicios!");
                default -> System.out.println("Has seleccionado una opción no válida");
            }

        } while (opcion != 0);

        GestorPersistencia.guardarCuenta(cuenta);
        sc.close();
    }
}
