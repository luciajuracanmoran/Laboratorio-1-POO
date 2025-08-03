import java.util.Scanner;

public class Batalla<Entrenador> {
    public void iniciarBatalla(Entrenador e1, Entrenador e2, Scanner sc) {
        for (int ronda = 0; ronda < 4; ronda++) {

        }

    }

    public int calcularBonus(String tipoA, String tipoB) {
        if ((tipoA.equals("Fuego") && tipoB.equals("Planta")) ||
            (tipoA.equals("Planta") && tipoB.equals("Agua")) ||
            (tipoA.equals("Agua") && tipoB.equals("Fuego")) ||
            (tipoA.equals("Eléctrico") && tipoB.equals("Agua"))) return 20;

        if ((tipoA.equals("Fuego") && tipoB.equals("Agua")) ||
            (tipoA.equals("Planta") && tipoB.equals("Fuego")) ||
            (tipoA.equals("Agua") && tipoB.equals("Planta")) ||
            (tipoA.equals("Agua") && tipoB.equals("Eléctrico"))) return -10;

        return 0;
    }
}

