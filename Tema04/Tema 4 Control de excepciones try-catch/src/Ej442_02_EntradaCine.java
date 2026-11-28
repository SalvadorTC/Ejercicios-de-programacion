import java.util.InputMismatchException;
import java.util.Scanner;

public class Ej442_02_EntradaCine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Edad: ");
            int edad = sc.nextInt();
            if (edad < 0){
                System.out.println("Edad no válida");
            } else if (edad < 12) {
                double precio = 4.5;
                System.out.println("Precio de tu entrada: " + precio + " €");
            } else if (edad > 65) {
                double precio = 5;
                System.out.println("Precio de tu entrada: " + precio + " €");
            } else {
                double precio = 8;
                System.out.println("Precio de tu entrada: " + precio + " €");
            }
        } catch (InputMismatchException e) {
            System.out.println("La edad tiene que ser un número entero, sin decimales ni letras.");
        }
        System.out.println("¡Disfruta de la película!");
    }
}