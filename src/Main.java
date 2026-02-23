// Clase principal
public class Main {

    public static void main(String[] args) {

        // Instanciación de objetos
        Estudiante estudiante1 = new Estudiante("Daniel", 22, 90, 85);
        Estudiante estudiante2 = new Estudiante("Ana", 21, 88, 92);

        // Uso de métodos
        estudiante1.mostrarInformacion();
        System.out.println("------------------");
        estudiante2.mostrarInformacion();
    }
}