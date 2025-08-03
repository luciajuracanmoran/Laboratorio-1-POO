public class Entrenador {
    private final String nombre;
    private final Pokemon[] equipo = new Pokemon[4];
    private final boolean[] usados = new boolean[4];
    private int rondasGanadas = 0;

    public Entrenador(String nombre) {
        this.nombre = nombre;
    }

    public void agregarPokemon(Pokemon p, int index) {
        equipo[index] = p;
    }

    public Pokemon seleccionarPokemon(int index) {
        if (!usados[index]) {
            usados[index] = true;
            return equipo[index];
        }
        return null;
    }

    public void ganarRonda() {
        rondasGanadas++;
    }

    public int getRondasGanadas() {
        return rondasGanadas;
    }

    public String getNombre() {
        return nombre;
    }
}

