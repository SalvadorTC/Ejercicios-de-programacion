public class DuplicarAhorro {
    public static void main(String[] args) {
        final double INTERES = 0.05;      // 5 % anual
        double capital = 1000.0;
        double objetivo = capital * 2;    // queremos llegar a 2000 €
        int anios = 0;

        while (capital < objetivo) {
            capital = capital + capital * INTERES;   // se suman los intereses del año
            anios++;
            System.out.printf("Año %d: %.2f €%n", anios, capital);
        }

        System.out.println("El dinero se duplica en " + anios + " años.");
    }
}
