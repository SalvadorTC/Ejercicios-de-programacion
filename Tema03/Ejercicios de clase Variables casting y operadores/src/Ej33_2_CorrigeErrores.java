public class Ej33_2_CorrigeErrores {
    public static void main(String[] args) {
        int maxIntentos = 3; // final MAX_INTENTOS no puede ser reescrito después
        int intentosUsados = 2; // intentosUsados no tenía un valor asociado
        var nombre = "Neo"; // nombre no tenía una cadena de texto asoxiada
        int jugadores = 2; // no se puede iniciar una variable por un número
        double metrosPorSegundo = 9.5; // velocidad en metros por segundo // v no explica los metros por segundo

        System.out.println(intentosUsados); // dejo esta línea porque aquí no hay errores
        maxIntentos = 5; // mismo fallo que la línea 3
        nombre = "Lucía";

        var puntuacion = 100;
        puntuacion = 150; //var no actúa como string, sino como int

        System.out.println("Nombre: " +nombre);
        System.out.println("Jugadores: " + jugadores);
        System.out.println("Intentos Máximos: " + maxIntentos);
        System.out.println("Velocidad: " + metrosPorSegundo);
        System.out.println("Puntuación: " + puntuacion);
    }
}
