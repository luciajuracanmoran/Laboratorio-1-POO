import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nombre del Entrenador 1: ");
            Entrenador entrenador1 = new Entrenador(sc.nextLine());
            
            System.out.print("Nombre del Entrenador 2: ");
            Entrenador entrenador2 = new Entrenador(sc.nextLine());
            
            System.out.println("Registro de Pokémon para " + entrenador1.getNombre());
            for (int i = 0; i < 4; i++) {
                System.out.println("Pokémon #" + (i + 1));
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Tipo (Fuego, Agua, Planta, Eléctrico): ");
                String tipo = sc.nextLine();
                System.out.print("Ataque: ");
                int ataque = Integer.parseInt(sc.nextLine());
                System.out.print("Defensa: ");
                int defensa = Integer.parseInt(sc.nextLine());
                System.out.print("Nombre de habilidad especial: ");
                String habilidad = sc.nextLine();
                System.out.print("Efecto (ataque, defensa, enemigo): ");
                String efecto = sc.nextLine();
                System.out.print("Cantidad de efecto: ");
                int cantidad = Integer.parseInt(sc.nextLine());
                System.out.print("Probabilidad de activación (0-100): ");
                int probabilidad = Integer.parseInt(sc.nextLine());
                
                Pokemon p = new Pokemon(nombre, tipo, ataque, defensa, habilidad, efecto, cantidad, probabilidad);
                entrenador1.agregarPokemon(p, i);
            }
            
            System.out.println("Registro de Pokémon para " + entrenador2.getNombre());
            for (int i = 0; i < 4; i++) {
                System.out.println("Pokémon #" + (i + 1));
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Tipo (Fuego, Agua, Planta, Eléctrico): ");
                String tipo = sc.nextLine();
                System.out.print("Ataque: ");
                int ataque = Integer.parseInt(sc.nextLine());
                System.out.print("Defensa: ");
                int defensa = Integer.parseInt(sc.nextLine());
                System.out.print("Nombre de habilidad especial: ");
                String habilidad = sc.nextLine();
                System.out.print("Efecto (ataque, defensa, enemigo): ");
                String efecto = sc.nextLine();
                System.out.print("Cantidad de efecto: ");
                int cantidad = Integer.parseInt(sc.nextLine());
                System.out.print("Probabilidad de activación (0-100): ");
                int probabilidad = Integer.parseInt(sc.nextLine());
                
                Pokemon p = new Pokemon(nombre, tipo, ataque, defensa, habilidad, efecto, cantidad, probabilidad);
                entrenador2.agregarPokemon(p, i);
            }
            
            Batalla batalla = new Batalla();
            batalla.iniciarBatalla(entrenador1, entrenador2, sc);
            
            System.out.println("\n--- Resultado Final ---");
            System.out.println(entrenador1.getNombre() + ": " + entrenador1.getRondasGanadas() + " rondas ganadas.");
            System.out.println(entrenador2.getNombre() + ": " + entrenador2.getRondasGanadas() + " rondas ganadas.");
            
            if (entrenador1.getRondasGanadas() > entrenador2.getRondasGanadas()) {
                System.out.println("¡" + entrenador1.getNombre() + " gana la batalla!");
            } else if (entrenador2.getRondasGanadas() > entrenador1.getRondasGanadas()) {
                System.out.println("¡" + entrenador2.getNombre() + " gana la batalla!");
            } else {
                System.out.println("¡La batalla termina en empate!");
            }
        }
    }
}