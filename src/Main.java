import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("=== RULETA RUSA (Máximo 6 jugadores) ===");
        System.out.print("¿Cuántos jugadores participan?: ");
        int num = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        if (num < 1 || num > 6) {
            System.out.println("Número no permitido. Se han asignado 6 jugadores por defecto.");
            num = 6;
        }

        // Inicializar objetos
        Resolver revolver = new Resolver(0, 0);
        Juego juego = new Juego(revolver);
        ArrayList<Jugador> lista = new ArrayList<>();

        for (int i = 1; i <= num; i++) {
            lista.add(new Jugador(i, "", true));
        }
        juego.setJugadores(lista);

        System.out.println("\nEl tambor ha girado... ¡Suerte!");
        System.out.println("Configuración inicial: " + revolver.toString());

        // Bucle con do-while y switch
        do {
            System.out.println("\n--- MENÚ DE JUEGO ---");
            System.out.println("1. Apretar gatillo (Siguiente turno)");
            System.out.println("2. Salir del juego");
            System.out.print("Selecciona una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    juego.ronda();
                    if (juego.finJuego()) {
                        System.out.println("\n¡Alguien ha caído! La partida ha terminado.");
                        opcion = 2; // Forzamos la salida al terminar el juego
                    }
                    break;
                case 2:
                    System.out.println("Saliendo de la partida...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opcion != 2);
        sc.close();
    }
}
