import java.util.Scanner;

public class Ejercicio02_Clasificador_de_notas {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce tu nota");
        int nota = Integer.parseInt(sc.nextLine());

        String tipoDeNota = switch (nota) {
            case 1, 2, 3, 4 -> "Suspenso";
            case 5 -> "Viernes";
            case 6, 7 -> "Fin de semana"; // Varios valores en el mismo case, separados por comas
            default -> "Día inválido";
        };
        System.out.println("Hoy es: " + tipoDeNota);
        sc.close();
    }
}
