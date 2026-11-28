public class programacion_estructurada_String {

    // Esto es una función, la variable está especificada.
    public static String HolaMundoF (String cadena1) {
        String nombre = cadena1;
        return nombre;
    }
    // Esto es un procedimiento, la variable NO está especificada.
    public static void HolaMundoP (String nombre) {
        System.out.println(nombre);
    }

    public static void main(String[] args) {
        String nombre = "Salvador";

        System.out.println(HolaMundoF(nombre));
        HolaMundoP(nombre);
    }
}
