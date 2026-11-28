public class Ej36_3_BooleanasPasoAPaso {
    public static void main(String[] args) {

        int edad = 16;
        boolean tieneCarnet = false;
        boolean esSocio = true;
        boolean r1 = edad >= 18 && tieneCarnet || esSocio;
        boolean r2 = edad >= 18 && (tieneCarnet || esSocio);
        boolean r3 = !tieneCarnet && edad + 5 > 20;
        boolean r4 = edad % 2 == 0 && !esSocio;
        boolean r5 = !(tieneCarnet || esSocio);

        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
        System.out.println("r4 = " + r4);
        System.out.println("r5 = " + r5);

        // Ejemplo de pasos para escribir r3:
//        1. !tieneCarnet  -> !false -> true
//        2. edad + 5      -> 21
//        3. 21 > 20       -> true
//        4. true && true  -> true

        //r1 y r2 solo se diferencian en unos paréntesis. ¿Por qué dan resultados distintos?
        //Porque sin paréntesis comprobaría de izquierda a derecha.

        //Aplica De Morgan a r5 y escríbela sin el ! delante del paréntesis. ¿Da lo mismo?
        //!tieneCarnet && !esSocio
        //Da lo mismo: false.
    }
}
