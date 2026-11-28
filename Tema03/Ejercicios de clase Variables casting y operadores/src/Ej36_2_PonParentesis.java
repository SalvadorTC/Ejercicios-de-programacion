public class Ej36_2_PonParentesis {
    public static void main(String[] args) {

        double nota1 = 6, nota2 = 8, nota3 = 7;
        double precio = 80, descuento = 25;
        double mediaMal = nota1 + nota2 + nota3 / 3;
        double media = (nota1 + nota2 + nota3) / 3;
        double precioFinal = precio - precio * descuento / 100;

        //Con paréntesis vale lo mismo, porque entre multiplicaciones divisiones hay propiedad conmutativa.
        double precioFinalParentesis = precio - precio * (descuento / 100);

        System.out.println("Sin paréntesis: " + (2 + 3 * 4 - 1));
        System.out.println("Objetivo 19: " + ((2 + 3) * 4 - 1));
        System.out.println("Objetivo 11: " + (2 + 3 * (4 - 1)));
        System.out.println("Objetivo 15: " + ((2 + 3) * (4 - 1)));
        System.out.println("Media mal calculada: " + mediaMal);
        System.out.println("Media bien calculada: " + media);
        System.out.println("Precio final: " + precioFinal);
        System.out.println("Precio final (con paréntesis): " + precioFinalParentesis);
    }
}
