import java.util.Scanner;

public class Ej432_01_ConversorTemperaturas {

    public static double celsiusAFahrenheit(double celsius) {
        double resultado = celsius * 9 / 5 + 32;
        return resultado;
    }

    public static double fahrenheitACelsius(double fahrenheit){
        double resultado = (fahrenheit - 32) * 5 / 9;
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("100ºC = " + celsiusAFahrenheit(100) + " ºF");
        System.out.print("Temperatura en ºC: ");
        double temperatura = Double.parseDouble(sc.nextLine());

        System.out.println(temperatura + " ºC = " + celsiusAFahrenheit(temperatura) + " ºF");
        System.out.println("Si sube 10 grados: " + celsiusAFahrenheit(temperatura + 10));
        System.out.println("Ida y vuelta de 25ºC: " + celsiusAFahrenheit(fahrenheitACelsius(25)) + " ºC");
        System.out.println();

        System.out.println("  ºC  | ºF");
        System.out.println("------+------");

        for (int x = 0; x < 40; x += 10){
            System.out.println( x + "|" + celsiusAFahrenheit(x));
        }
    }
}
