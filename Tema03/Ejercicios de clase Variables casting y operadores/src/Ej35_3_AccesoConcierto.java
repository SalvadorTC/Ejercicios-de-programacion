public class Ej35_3_AccesoConcierto {
    public static void main(String[] args) {
        int edad = 16;
        boolean tieneEntrada = true;
        boolean vaAcompanado = true;
        String tipoEntrada = "VIP";
        boolean puedeEntrar = tieneEntrada == true && (edad >= 18 || vaAcompanado == true);
        boolean esVip = tipoEntrada.equals("VIP");
        String entrar = esVip == true && puedeEntrar ? "Puedes entrar a la zona VIP" : "No puedes entrar a la pista";

        System.out.println("Puede entrar: " + puedeEntrar);
        System.out.println(entrar);
        System.out.println("Edad el próximo concierto: " + edad + 2); //Sin paréntesis, edad y 2 no se suman, se tratan como cadenas de texto.
        System.out.println("Edad el próximo concierto: " + (edad + 2)); // Con paréntesis, edad y 2 se suman.
    }
}
