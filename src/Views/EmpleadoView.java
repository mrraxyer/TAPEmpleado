package Views;

import java.util.Scanner;
import Models.Empleado;

public class EmpleadoView {
    private Scanner scanner;

    // Constructor
    public EmpleadoView() {
        this.scanner = new Scanner(System.in);
    }

    // Método para capturar datos del empleado
    public Empleado capturarDatos() {
        System.out.println("Nombre del empleado:");
        String nombre = scanner.nextLine();

        System.out.println("Horas trabajadas:");
        int horas = scanner.nextInt();

        System.out.println("Pago por hora:");
        double pagoHora = scanner.nextDouble();
        scanner.nextLine(); // Consumir el salto de línea

        return new Empleado(nombre, horas, pagoHora);
    }

    // Método para mostrar el reporte del empleado
    public void mostrarReporte(Empleado empleado) {
        System.out.println("\n========== REPORTE DEL EMPLEADO ==========");
        System.out.println("Empleado: " + empleado.getNombre());
        System.out.println("Horas trabajadas: " + empleado.getHoras());
        System.out.println("Pago por hora: $" + empleado.getPagoHora());
        System.out.println("Salario calculado: $" + empleado.calcularSalario());
        System.out.println(empleado.obtenerCategoriaSalario());
        System.out.println("==========================================\n");
    }

    // Método para cerrar el scanner
    public void cerrar() {
        scanner.close();
    }
}

