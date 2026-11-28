import java.util.Scanner;

public class Ejercicio01_Par_impar_o_cero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número");
        int numero = Integer.parseInt(sc.nextLine());

        String respuesta;

        if (numero % 2 == 0) {
            respuesta = numero + " es par";
        } else {
            respuesta = numero + " es impar";
        }
        System.out.println(respuesta);

        sc.close();
    }
}
