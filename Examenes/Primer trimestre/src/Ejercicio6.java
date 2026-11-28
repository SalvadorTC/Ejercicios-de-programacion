import java.util.Scanner;

public class Ejercicio6 {
    public static void dibujarLinea (int n){
        while (n>0){
            System.out.print("*");
            n --;
        }
        System.out.println();
    }

    public static void dibujarRectangulo(int ancho, int alto){
        while(alto>0){
            dibujarLinea(ancho);
            alto --;
        }
    }
    public static void main(String[] args) {
        
    }
}
