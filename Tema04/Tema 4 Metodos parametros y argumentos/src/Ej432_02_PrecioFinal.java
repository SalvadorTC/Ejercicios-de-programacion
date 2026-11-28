public class Ej432_02_PrecioFinal {
    public static double calcularPrecioFinal(double precio, int unidades, int descuento){
        double resultado = precio * unidades * (100 - descuento) / 100;
        return resultado;
    }

    public static void mostrarTicket(String producto, int unidades, double total){
        System.out.println("--- TICKET ---");
        System.out.println("Producto: " + producto + " x" + unidades);
        System.out.println("Total: " + total  + " €");
    }

    public static void main(String[] args) {

        double precioCamiseta = 15.0;
        int cantidad = 3;
        int rebaja = 20;
        mostrarTicket("Camiseta", cantidad, calcularPrecioFinal(precioCamiseta, cantidad, rebaja));

        System.out.println();

        mostrarTicket("Zapatillas", 1, calcularPrecioFinal(60, 1, 10));

        System.out.println("Con los argumentos cambiados de orden: " + calcularPrecioFinal(precioCamiseta, rebaja, cantidad) + " € (¡incorrecto!)");
    }
}