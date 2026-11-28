import  java.util.Scanner;

 class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = 0;
        do {
            try {
                System.out.print("Introduce N: ");
                N = Integer.parseInt(sc.nextLine());
                if (N<0) {
                    System.out.println("El número debe ser mayor que 0");
                }else{
                    int i = 0;
                    int suma = 0;
                    int pares = 0;

                    for (i=1; i<=N; i++){
                        if (i % 2 == 0){
                            pares = pares + 1;
                        }
                        suma = suma + i;
                        System.out.print(i + " ");
                    }

                    System.out.println();
                    System.out.println("Suma: " + suma);
                    System.out.print("Pares: " + pares);
                }
            }catch (NumberFormatException e){
                System.out.println("Error: debes introducir un número entero");
            }
        }while (N<0);
    }
}