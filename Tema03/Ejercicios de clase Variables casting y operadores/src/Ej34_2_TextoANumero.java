public class Ej34_2_TextoANumero {
    public static void main(String[] args) {
        String edadTexto = "17";
        String precioTexto = "4.50";
        String socioTexto = "true";

        System.out.println("Sin convertir: " + edadTexto + 1); // Sale 171 porque trata los números como una cadena de texto

    }
}