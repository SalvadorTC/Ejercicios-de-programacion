public class Ej34_3_MediaNotas {

    public static void main(String[] args) {
        int nota1 = 7;
        int nota2 = 8;
        int nota3 = 8;
        int suma = nota1 + nota2 + nota3;
        int mediaEntera = (nota1 + nota2 + nota3) / 3;
        double mediaMal = (nota1 + nota2 + nota3) / 3;
        double mediaBien = (double) (nota1 + nota2 + nota3) / 3;
        int mediaTruncada = (int) mediaBien;
        long mediaRedondeada = Math.round(mediaBien);

        System.out.println("Suma de notas: " + suma);
        System.out.println("Media (mal calculada): " + mediaMal);
        System.out.println("Media (bien calculada): " + mediaBien);
        System.out.println("Media truncada: " + mediaTruncada);
        System.out.println("Media redondeada: " + mediaRedondeada);

        //¿Por qué la 2 da 7.0 si la variable es double?
        //Porque la operación se hace antes de la conversión a decimal.

        // Si la nota del boletín se pusiera con la forma 4, ¿saldría perjudicado el alumno? ¿Qué forma sería la justa?
        //La nota truncada perjudicaría al alumno, porque con la redondeada seria un 8.
    }
}
