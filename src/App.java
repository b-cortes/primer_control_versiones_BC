import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
            // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Pedir al usuario que ingrese un saludo
        System.out.print("Escribe un saludo: ");
        String saludo = scanner.nextLine();

        // Mostrar el saludo del usuario
        System.out.println("Tú dijiste: " + saludo);

        // Responder con un saludo propio
        System.out.println("¡Hola! Encantado de saludarte también 😊");

        // Cerrar el scanner
        scanner.close();
    }
}
