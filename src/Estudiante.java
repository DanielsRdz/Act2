// Clase que representa a un estudiante
public class Estudiante {

    // Atributos
    private String nombre;
    private int edad;
    private double calificacion1;
    private double calificacion2;

    // Constructor
    public Estudiante(String nombre, int edad, double calificacion1, double calificacion2) {
        this.nombre = nombre;
        this.edad = edad;
        this.calificacion1 = calificacion1;
        this.calificacion2 = calificacion2;
    }

    // Método para calcular el promedio
    public double calcularPromedio() {
        return (calificacion1 + calificacion2) / 2;
    }

    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + calcularPromedio());
    }
}