import java.util.ArrayList;

public class Juego {
    private ArrayList<Jugador> jugadores;
    private Resolver resolver;

    public Juego(Resolver resolver) {

        this.resolver = resolver;
    }

    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(ArrayList<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public Resolver getResolver() {
        return resolver;
    }

    public void setResolver(Resolver resolver) {
        this.resolver = resolver;
    }

    public void anadirJugador(Jugador jugador) {
        if (jugadores.isEmpty()) {
            System.out.println("No tiene jugadores para esta juego");
        }

        jugadores.add(jugador);
    }

    public boolean finJuego() {
        for (Jugador jugador : jugadores) {
            if (!jugador.isVivo()) {
                return true;
            }
        }
        return false;
    }

    public void ronda() {
        System.out.println("--- Iniciando nueva ronda ---");

        for (Jugador jugador : jugadores) {
            // 1. El jugador se dispara
            System.out.println("El " + jugador.getNombre() + " se apunta y aprieta el gatillo...");

            // 2. El método disparar(revolver) debe actualizar el estado 'vivo' del jugador
            jugador.disparar(resolver);

            // 3. Informar estado y verificar si el juego terminó
            if (finJuego()) {
                System.out.println("¡BANG! " + jugador.getNombre() + " ha muerto.");
                System.out.println("La partida ha terminado.");
                return; // Salimos del método ronda inmediatamente
            } else {
                System.out.println(jugador.getNombre() + " ha tenido suerte y sigue vivo.");
            }
        }

    }
}
