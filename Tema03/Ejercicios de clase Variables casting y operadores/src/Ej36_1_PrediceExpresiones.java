public class Ej36_1_PrediceExpresiones {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;
        int c = 3;

        System.out.println("A) " + (a + b * c));
        System.out.println("B) " + ((a + b) * c));
        System.out.println("C) " + (a * b % c));
        System.out.println("D) " + (a - b - c));
        System.out.println("E) " + (12 / b * c));
        System.out.println("F) " + (12 / (b * c)));
        System.out.println("G) " + (a + b * c / 2));
        System.out.println("H) " + (a + b * c > 10));
    }
}
