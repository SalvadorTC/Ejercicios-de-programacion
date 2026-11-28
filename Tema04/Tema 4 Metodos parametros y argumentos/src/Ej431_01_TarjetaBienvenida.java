import java.util.Scanner;

public class Ej431_01_TarjetaBienvenida {

    public static void dibujarLinea(){
        System.out.println("==============================");
        return;
    }
    public static void saludar(String nombre){
        System.out.println("¡Hola, " + nombre + "! Bienvenido/a a 1º DAM.");
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre1 = "Ana";
        String nombre2 = "Luis";

        System.out.print("¿Cómo te llamas? ");
        String nombre = sc.nextLine();

        dibujarLinea();
        saludar(nombre1);
        saludar(nombre2);
        saludar(nombre);
        dibujarLinea();
    }
}