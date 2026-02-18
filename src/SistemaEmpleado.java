import Controllers.EmpleadoController;
import Views.EmpleadoView;

public class SistemaEmpleado {

    public static void main(String[] args) {
        // Inicializar la Vista
        EmpleadoView view = new EmpleadoView();

        // Inicializar el Controlador con la Vista
        EmpleadoController controller = new EmpleadoController(view);

        // Procesar los datos del empleado
        controller.procesarEmpleado();

        // Cerrar la vista
        view.cerrar();
    }
}