public class Ej35_1_Hucha {
    public static void main(String[] args) {
        int ahorro = 50;
        System.out.println("Inicio: " + ahorro);
        ahorro += 20;
        System.out.println("Tras += 20: " + ahorro);
        ahorro -= 15;
        System.out.println("Tras -= 15: " + ahorro);
        ahorro *= 2;
        System.out.println("Tras *= 2: " + ahorro);
        ahorro /= 4;
        System.out.println("Tras /= 4: " + ahorro);
        ahorro %= 10;
        System.out.println("Tras %= 10: " + ahorro);
        ahorro ++;
        System.out.println("Tras ++: " + ahorro);
    }
}
