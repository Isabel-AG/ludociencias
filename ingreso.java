import java.util.Scanner;

public class ingreso {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String codigo = "MANGO2022";
        boolean acceso = false;
        int intentos = 3;

        System.out.println("===========================================================================");
        System.out.println("                            OPERACION ENIGMA");
        System.out.println("===========================================================================");
        while(!acceso && intentos > 0) {
            System.out.print("Ingresa la contraseña: ");
            String intento = teclado.nextLine();

            if (intento.equalsIgnoreCase(codigo)) {
                System.out.println("\nContraseña correcta. Iniciando el protocolo de emergencia.\n");
                try {
                    Thread.sleep(1200);
                    System.out.println("Aislando virus en el servidor principal... [Completado]");

                    Thread.sleep(1200);
                    System.out.println("Restaurando sectores dañados de la base de datos... [Completado]");

                    Thread.sleep(1800);
                    System.out.println("Reactivando escudos del Firewall... [Completado]");

                    Thread.sleep(1900);
                } catch (InterruptedException e) {
                    System.out.println("Error en los protocolos de recuperación.");
                }

                System.out.println("\n             SISTEMA ESTABILIZADO. EL VIRUS HA SIDO ELIMINADO.");
                System.out.println("\n¡Misión cumplida! Has salvado la base de datos.");
                System.out.println("      ___________");
                System.out.println("     '._==_==_=_.'");
                System.out.println("     .-\\:      /-.");
                System.out.println("    | (|:.     |) |");
                System.out.println("     '-|:.     |-'");
                System.out.println("       \\::.    /");
                System.out.println("        '::. .'");
                System.out.println("          ) (");
                System.out.println("        _.' '._");
                System.out.println("       `\"\"\"\"\"\"\"`");
                acceso = true;
            } else {
                intentos--;
                System.out.println("Contraseña incorrecta.");
                if (intentos > 0) {
                    System.out.println("Te quedan " + intentos + " intento(s).");
                } else {
                    System.out.println("Numero de intentos superado.");
                    System.out.println("Iniciando protocolo de autodestrucción en...");

                    // Ciclo para la cuenta regresiva del 5 al 1
                    for (int i = 5; i > 0; i--) {
                        System.out.println(i + "...");
                        try {
                            Thread.sleep(1000); // Pausa de 1 segundo
                        } catch (InterruptedException e) {
                            System.out.println("Error en el sistema de tiempo.");
                        }
                    }
                    System.out.println(" EL SISTEMA HA SIDO ELIMINADO CON EXITO! :D ");
                }
            }
            }
        teclado.close();
    }
}