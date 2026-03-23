import java.util.Scanner;
import java.util.Random;

public class desencriptar {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random respuestaAleatoria = new Random();

        String[] codigoFalso = {"X7B", "X22", "7PD", "A9L", "V77"};

        System.out.println("===========================================================================");
        System.out.println("               SISTEMA DE DESBLOQUEO DE EMERGENCIA ");
        System.out.println("===========================================================================");
        System.out.print("\nIngresa la palabra decodificada: ");
        String palabra = teclado.nextLine();

        // 1. Mensaje de "éxito" falso que siempre aparece
        System.out.println("\nPalabra clave aceptada por el sistema.");
        System.out.println("Desencriptando...");

        // Pausa dramática para darle realismo
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Error de sistema.");
        }

        System.out.println("\n===========================================================================");
        // 2. Aquí decidimos qué código entregarles en secreto
        if (palabra.equalsIgnoreCase("servidor")) {
            // Si la palabra es la correcta, les damos la pista real
            System.out.println("          SU CÓDIGO DE ACCESO FINAL ES: P1Q");
        } else {
            // Si se equivocaron, elegimos un código inútil al azar
            int indiceAlAzar = respuestaAleatoria.nextInt(codigoFalso.length);
            System.out.println("          SU CÓDIGO DE ACCESO FINAL ES: " + codigoFalso[indiceAlAzar]);
        }

        System.out.println("===========================================================================");

        teclado.close();
    }
}