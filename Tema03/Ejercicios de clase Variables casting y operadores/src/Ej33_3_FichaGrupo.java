public class Ej33_3_FichaGrupo {
    enum Turno {MAÑANA, TARDE}

    public static void main(String[] args) {

        final int MAX_ALUMNOS = 30;
        final String NOMBRE_GRUPO = "1ª DAM";
        int alumnosMatriculados = 24;
        Turno turnoGrupo = Turno.MAÑANA;
        String delegado = null;

        int plazasLibres = MAX_ALUMNOS - alumnosMatriculados;

        System.out.println("=== FICHA DEL GRUPO ===");
        System.out.println("Grupo: " + NOMBRE_GRUPO);
        System.out.println("Turno: " + turnoGrupo);
        System.out.println("Matriculados: " + alumnosMatriculados + " de " + MAX_ALUMNOS);
        System.out.println("Plazas libres: " + plazasLibres);

        if (delegado != null) {
            System.out.println("Delegado: " + delegado.toUpperCase());
        } else {
            System.out.println("No hay delegado");
        }

        delegado = "Marta";

        if (delegado != null) {
            System.out.println("Delegado: " + delegado.toUpperCase());
        } else {
            System.out.println("No hay delegado");
        }
    }
}