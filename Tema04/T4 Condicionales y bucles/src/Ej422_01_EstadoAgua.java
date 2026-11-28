import java.util.Scanner;

public class Ej422_01_EstadoAgua {
    public static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la temperatura del agua (ºC)");
        double temperatura = Double.parseDouble(sc.nextLine());

        String agua = "";

        if (temperatura <= 0) {
            agua = "El agua está congelada (hielo).";
        }

        if (temperatura >= 100) {
            agua = "El agua está hirviendo (vapor).";
        }

        if (temperatura >0 && temperatura < 100) {
            agua = "El agua está en estado líquido.";
        }

        System.out.println("Temperatura del agua: " + temperatura);
        System.out.println( agua );
        System.out.println("Fin del programa.");
    }
}