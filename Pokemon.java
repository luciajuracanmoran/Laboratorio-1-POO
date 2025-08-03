public class Pokemon {
    private final String nombre;
    private final String tipo;
    private final int ataque;
    private final int defensa;
    private final String habilidad;
    private final String efecto; 
    private final int cantidadEfecto;
    private final int probabilidad; 

    private boolean habilidadActiva = false;
    private int rondasRestantes = 0;

    public Pokemon(String nombre, String tipo, int ataque, int defensa,String habilidad, String efecto, int cantidadEfecto, int probabilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
        this.efecto = efecto;
        this.cantidadEfecto = cantidadEfecto;
        this.probabilidad = probabilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public boolean intentarActivarHabilidad() {
        int random = (int)(Math.random() * 100); // 0 a 99
        if (random < probabilidad) {
            habilidadActiva = true;
            rondasRestantes = 2;
            return true;
        }
        return false;
    }

    public int aplicarEfectoSobrePropioAtaque(int baseAtaque) {
        if (habilidadActiva && rondasRestantes > 0 && efecto.equals("ataque")) {
            return baseAtaque + cantidadEfecto;
        }
        return baseAtaque;
    }

    public int aplicarEfectoSobrePropiaDefensa(int baseDefensa) {
        if (habilidadActiva && rondasRestantes > 0 && efecto.equals("defensa")) {
            return baseDefensa + cantidadEfecto;
        }
        return baseDefensa;
    }

    public int aplicarEfectoSobreEnemigo(int ataqueEnemigo) {
        if (habilidadActiva && rondasRestantes > 0 && efecto.equals("enemigo")) {
            return ataqueEnemigo - cantidadEfecto;
        }
        return ataqueEnemigo;
    }

    public void consumirHabilidad() {
        if (habilidadActiva && rondasRestantes > 0) {
            rondasRestantes--;
            if (rondasRestantes == 0) {
                habilidadActiva = false;
            }
        }
    }

    public boolean estaHabilidadActiva() {
        return habilidadActiva;
    }
}

