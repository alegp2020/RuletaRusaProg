public class Jugador {
    private int id;
    private String nombre;
    private boolean vivo;

    public Jugador(int id, String nombre, boolean vivo) {
        this.id = id;
        this.nombre = "Jugador " + id;
        this.vivo = vivo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public void disparar(Resolver r){
        if(r.disparar()){
            this.vivo = false;
            System.out.println("Disparado ha muerto");
        }else {
            System.out.println("No Disparado sigue vivo");
            r.siguienteBala();
        }
    }
}
