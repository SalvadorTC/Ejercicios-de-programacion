public class Ej35_2_RepartoCaramelos {
    public static void main(String[] args) {
        int caramelos = 47;
        int ninos = 6;
        int reparto = caramelos / ninos;
        int sobra = caramelos % ninos;
        double repartoExacto = (double) caramelos / ninos;
        boolean sobranCaramelos = sobra != 0;
        boolean repartoJusto = sobra == 0;
        boolean tocanMasDeCinco = reparto > 5;

        System.out.println("Cada niño recibe: " + reparto + " caramelos");
        System.out.println("Sobran: " + sobra + " caramelos");
        System.out.println("Reparto exacto (si se pudieran partir): " + repartoExacto);
        System.out.println("¿Sobra alguno?: " + sobranCaramelos);
        System.out.println("¿Reparto justo?: " + repartoJusto);
        System.out.println("¿Tocan a más de 5?: " + tocanMasDeCinco);
    }
}
