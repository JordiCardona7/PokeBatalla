public class Pokemon {
    private String nombre;
    private Tipo tipo;
    private int ataque;
    private int defensa;
    private Habilidad habilidad;
    private int rondasConHabilidadActiva;


    public Pokemon(String nombre, Tipo tipo, int ataque, int defensa, Habilidad habilidad){
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
        rondasConHabilidadActiva = 0;
    }

    public int getRondasConHabilidadActiva() {
        return rondasConHabilidadActiva;
    }

    public void setRondasConHabilidadActiva(int rondasConHabilidadActiva) {
        this.rondasConHabilidadActiva = rondasConHabilidadActiva;
    }

    public Habilidad getHabilidad() {
        return habilidad;
    }

    public void setHabilidad(Habilidad habilidad) {
        this.habilidad = habilidad;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
