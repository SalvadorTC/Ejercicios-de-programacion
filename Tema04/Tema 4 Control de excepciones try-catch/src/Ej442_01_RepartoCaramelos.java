import java.util.FormatFlagsConversionMismatchException;
import java.util.Scanner;

public class Ej442_01_RepartoCaramelos {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        try{
            System.out.print("¿Cuántos caramelos hay? ");
            int caramelos = Integer.parseInt(sc.nextLine());
            System.out.print("¿Entre cuántos niños se reparten? ");
            int ninos = Integer.parseInt(sc.nextLine());

            int resultado = caramelos/ninos;
            int sobra = caramelos % resultado;
            System.out.println("Cada niño recibe " + resultado + " caramelos y sobran " + sobra);
        } catch (NumberFormatException e){
            System.out.println("Error: tienes que escribir un número entero.");
        } catch (ArithmeticException e){
        System.out.println("Error: no se pueden repartir caramelos entre 0 niños.");
        }
        System.out.println("Fin del reparto.");
    }
}