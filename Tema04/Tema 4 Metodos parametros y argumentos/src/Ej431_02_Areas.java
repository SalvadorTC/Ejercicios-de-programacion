import java.util.Scanner;

public class Ej431_02_Areas {

    public static double areaRectangulo(double base, double altura) {
        double resultado = base * altura;
        return resultado;
    }

    public static double areaCirculo(double radio) {
        double resultado = Math.PI * radio * radio;
        return resultado;
    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        System.out.print("Largo del césped (m): ");
        double largo = Double.parseDouble(sc.nextLine());

        System.out.print("Ancho del césped (m): ");
        double ancho = Double.parseDouble(sc.nextLine());

        System.out.print("Radio del césped (m): ");
        double radio = Double.parseDouble(sc.nextLine());

        double cortar = areaRectangulo(largo,ancho) - areaCirculo(radio);

        System.out.println("Área del césped (m): " + areaRectangulo(largo,ancho) + " m" + "\u00B2");
        System.out.println("Área de la fuente (m): " + areaCirculo(radio) + " m" + "\u00B2");
        System.out.println("Césped que hay que cortar: " + cortar + " m" + "\u00B2");
    }
}