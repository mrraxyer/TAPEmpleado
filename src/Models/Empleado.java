package Models;

public class Empleado {
    private String nombre;
    private int horas;
    private double pagoHora;

    // Constructor
    public Empleado(String nombre, int horas, double pagoHora) {
        this.nombre = nombre;
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getHoras() {
        return horas;
    }

    public double getPagoHora() {
        return pagoHora;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public void setPagoHora(double pagoHora) {
        this.pagoHora = pagoHora;
    }

    // Método para calcular el salario
    public double calcularSalario() {
        return horas * pagoHora;
    }

    // Método para obtener la categoría de salario
    public String obtenerCategoriaSalario() {
        double salario = calcularSalario();
        if (salario > 10000) {
            return "Empleado con salario alto.";
        } else {
            return "Empleado con salario regular.";
        }
    }
}

