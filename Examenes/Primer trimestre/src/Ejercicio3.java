import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Primer número: ");
        int num1 = Integer.parseInt(sc.nextLine());

        System.out.print("Segundo número: ");
        int num2 = Integer.parseInt(sc.nextLine());

        System.out.println("1.Suma    2.Resta    3.Multiplicar    4.Dividir");
        int opcion = Integer.parseInt(sc.nextLine());

        int resultado = 0;

        switch (opcion){
            case 1:
                resultado = num1 + num2;
                System.out.println("Opción: " + opcion);
                System.out.println("Resultado: " + resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.println("Opción: " + opcion);
                System.out.println("Resultado: " + resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.println("Opción: " + opcion);
                System.out.println("Resultado: " + resultado);
                break;
            case 4:
                try {
                    resultado = num1 / num2;
                    System.out.println("Opción: " + opcion);
                    System.out.println("Resultado: " + resultado);
                    break;
                }catch (ArithmeticException e){
                    System.out.println("Error: no se puede dividir entre 0");
                }
                break;
            default:
                System.out.println("Opción no válida");
                break;
        }
    }
}
