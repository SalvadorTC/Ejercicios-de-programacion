import java.util.Scanner;

public class Ej37_1_TicketCafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double IVA_HOSTELERIA = 0.10;

        System.out.print("Producto: ");
        String producto = sc.nextLine();

        System.out.print("Unidades: ");
        int unidades = Integer.parseInt(sc.nextLine());

        System.out.print("recio por unidad (sin IVA): ");
        double precioSinIVA = Double.parseDouble(sc.nextLine());

        double precioBase = precioSinIVA * unidades;
        double IVA = precioBase * IVA_HOSTELERIA;
        double precioConIVA = precioSinIVA * unidades + IVA;


        System.out.println();

        System.out.println("===== CAFETERÍA LITTERATOR =====");
        System.out.println(unidades + " x " + producto);
        System.out.println("Base imponible: " + precioBase + " €");
        System.out.println("IVA (10 %): " + String.format("%.2f", IVA) + " €");
        System.out.println("Total: " + String.format("%.2f", precioConIVA) + " €");
        System.out.println("================================");
    }
}
