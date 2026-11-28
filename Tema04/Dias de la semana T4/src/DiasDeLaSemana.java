public class DiasDeLaSemana {
    public static void main() {
        int dia = 5;

        String diaDeLaSemana;

        if (dia == 1) {
            diaDeLaSemana = "Lunes";
        } else if (dia == 2) {
            diaDeLaSemana = "Martes";
        } else if (dia == 3) {
            diaDeLaSemana = "Miércoles";
        } else if (dia == 4) {
            diaDeLaSemana = "Jueves";
        } else if (dia == 5) {
            diaDeLaSemana = "Viernes";
        } else if (dia == 6) {
            diaDeLaSemana = "Sábado";
        } else if (dia == 7) {
            diaDeLaSemana = "Domingo";
        } else {
            diaDeLaSemana = "Día no válido";
        }
        System.out.println(diaDeLaSemana);
    }
}