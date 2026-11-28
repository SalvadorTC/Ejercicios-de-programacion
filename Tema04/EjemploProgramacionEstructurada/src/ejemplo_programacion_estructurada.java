public class ejemplo_programacion_estructurada {

    public static int Sumar (int num1, int num2) {
        int resultado = num1 + num2;
        return resultado;
    }

    public static int Restar (int num1, int num2) {
        int resultado = num1 - num2;
        return resultado;
    }

    public static void Multiplicacion (int num1, int num2) {
        System.out.println(num1 * num2);
    }

    public static void main(String[] args) {

        int numA1 = 3, numA2 = 2;
        int numB1 = 4, numB2 = 6;
        int numC1 = 7, numC2 = 8;


        int sumaA = Sumar(numA1, numA2);
        int sumaB = Sumar(numB1, numB2);
        int sumaC = Sumar(numC1, numC2);

        int RestaA = Restar(numA1, numA2);

        System.out.println(sumaA);
        System.out.println(sumaB);
        System.out.println(sumaC);
        System.out.println(RestaA);
        System.out.println("Multiplicación por procedimiento:");
        Multiplicacion(numA1, numA2);
    }
}
