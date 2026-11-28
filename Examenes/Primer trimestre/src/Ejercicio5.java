import java.util.Scanner;

public class Ejercicio5 {
    public static double celsiusAFarenheit(double celsius){
        double resultado = celsius * 1.8 + 32;
        return resultado;
    }

    public static String clasificar(double celsius){
        String temperatura = "";
        if(celsius < 10){
            temperatura = "Frío";
        }else if (celsius >=10 || celsius <=25) {
            temperatura = "Templado";
        }else{
            temperatura = "Calor";
        }
        return temperatura;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Temperatura en ºC: ");
        int celsius = Integer.parseInt(sc.nextLine());

    }
}
