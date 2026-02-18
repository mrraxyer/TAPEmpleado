package Controllers;

import Models.Empleado;
import Views.EmpleadoView;

public class EmpleadoController {
    private EmpleadoView view;
    private Empleado modelo;

    // Constructor
    public EmpleadoController(EmpleadoView view) {
        this.view = view;
    }

    // Método para procesar el empleado
    public void procesarEmpleado() {
        // Capturar datos a través de la vista
        this.modelo = view.capturarDatos();

        // Mostrar el reporte a través de la vista
        view.mostrarReporte(modelo);
    }
}

