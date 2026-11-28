public class Ej431_03_ImprimirODevolver {
    public static void mostrarDoble(int n) {
        int resultado = n * 2;
        System.out.println("El doble de " + n + " es " + resultado);
    }
    public static int doble(int n){
        int resultado = n * 2;
        return resultado;
    }

    public static void main(String[] args) {

        int sumaDoble = doble(5) + doble(3);

        mostrarDoble(5);
        System.out.println("doble(5) + doble 3 = " + sumaDoble);
        System.out.println("doble(doble(4)) = " + doble(doble(4)));

        if (doble(7) > 10) {
            System.out.println("El doble de 7 es mayor que 10");
        }

//        int x = mostrarDoble(5);  //java: incompatible types: void cannot be converted to int
    }
}
