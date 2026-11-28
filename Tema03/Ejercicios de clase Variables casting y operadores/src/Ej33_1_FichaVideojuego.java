public class Ej33_1_FichaVideojuego {
    public static void main(String[] args) {
        String fichaVideojuego = "===FICHA DEL VIDEOJUEGO===";
        String ofertaVideojuego = "===TRAS LA OFERTA===";
        String titulo = "Aventura en Aranjuez";
        int anio = 2025;
        double precio = 59.99;
        boolean estaDisponible = true;
        var plataforma = "PC";
        var jugadoresMaximos = 4;
        System.out.println(fichaVideojuego);
        System.out.println("Título: " + titulo);
        System.out.println("Año: " + anio);
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Jugadores máximos: " + jugadoresMaximos);
        System.out.println("Precio: " + precio + " €");
        System.out.println("¿Disponible?: " + estaDisponible);

        precio = 39.99;
        estaDisponible = false;

        System.out.println(ofertaVideojuego);
        System.out.println("Precio: " + precio + " €");
        System.out.println("¿Disponible?: " + estaDisponible);
    }
}