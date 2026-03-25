import java.util.Random;

public class Resolver {
    private int posicionActual;
    private int posicionBala;

    public Resolver(int posicionActual, int posicionBala) {
        Random aleatorio = new Random();
        this.posicionActual = aleatorio.nextInt(6);
        this.posicionBala = aleatorio.nextInt(6);
    }

    public int getPosicionActual() {
        return posicionActual;
    }

    public void setPosicionActual(int posicionActual) {
        this.posicionActual = posicionActual;
    }

    public int getPosicionBala() {
        return posicionBala;
    }

    public void setPosicionBala(int posicionBala) {
        this.posicionBala = posicionBala;
    }

    //FUNCIONES
    public boolean disparar(){
        if(posicionActual==posicionBala) {
            return true;
        }else {
            return false;
        }
    }

    public void siguienteBala(){
        if(posicionActual == 6){
            posicionActual = 1;
        }else{
            posicionActual++;
        }
    }

    @Override
    public String toString() {
        return "Resolver{" +
                "posicionActual=" + posicionActual +
                ", posicionBala=" + posicionBala +
                '}';
    }
}
