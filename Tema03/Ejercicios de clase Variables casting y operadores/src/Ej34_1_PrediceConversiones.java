public class Ej34_1_PrediceConversiones {
    public static void main(String[] args) {
        int unidades = 7;
        double precioUnidad = 2.75;
        double temperatura = 21.8;

        double unidadesDecimal = unidades; // A) Implícita int -> double
        double importe = unidades * precioUnidad;  // B) Implícita int -> double
        int temperaturaEntera = (int) temperatura;  // C) Explícita (trunca) double -> int
        long temperaturaRedondeada = Math.round(temperatura); // D) Explícita, si no se indicase el redondeo se truncaría
        int importeEntero = (int) importe; // E) Explícita double -> int
        String texto = "Unidades: " + unidades; // F) Implpícita (concatenación) double -> String

        System.out.println("A) " + unidadesDecimal);
        System.out.println("B) " + importe);
        System.out.println("C) " + temperaturaEntera);
        System.out.println("D) " + temperaturaRedondeada);
        System.out.println("E) " + importeEntero);
        System.out.println("F) " + texto);
    }
}