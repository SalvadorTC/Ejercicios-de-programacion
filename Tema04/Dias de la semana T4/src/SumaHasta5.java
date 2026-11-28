public class SumaHasta5 {
    public static void main(String[] args) {

        int contador = 0;
        int suma = 0;
        while (contador<5) {
            contador = contador + 1;
            suma = suma + contador;
        }
        System.out.println(suma);
    }
}