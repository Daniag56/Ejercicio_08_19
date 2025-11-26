import java.util.Scanner;

public class Conversiones {

    /**
     * Funcion para convertir un numero decimal a Binario,Octal o hexadecimal
     * @param base
     * @param numero
     * @return numero
     */
    public static int conversion(int base, int numero) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Introduzca el numero a convertir: ");
            numero = sc.nextInt();
            System.out.println(
                    "Introduzca el tipo de conversion a realizar: 1.Binario, 2.Hexadecimal, 3.Octal");
            base = sc.nextInt();
            String resultado = " ";
            switch (base) {
                case 1 -> {
                    System.out.println("Conversion a Binario");

                    while (numero > 0) {
                        int resto = numero % 2;
                        resultado = resto + resultado;
                        numero = numero / 2;
                    }
                }
                case 2 -> {
                    System.out.println("Conversion a Hexadecimal");
                    resultado = " ";
                    while (numero > 0) {
                        int resto = numero % 16;
                        String digito;

                        if (resto < 10) {
                            digito = String.valueOf(resto);
                        } else {
                            digito = switch (resto) {
                                case 10 -> "A";
                                case 11 -> "B";
                                case 12 -> "C";
                                case 13 -> "D";
                                case 14 -> "E";
                                case 15 -> "F";
                                default -> "?";
                            };
                        }

                        resultado = digito + resultado;
                        numero = numero / 16;
                    }
                }
                case 3 -> {
                    System.out.println("Conversion a Octal");
                    resultado = " ";
                    while (numero > 0) {
                        int resto = numero % 8;
                        resultado = resto + resultado;
                        numero = numero / 8;
                    }
                }
                default -> {
                    System.out.println("La base seleccionada no es correcta o no esta dentro del programa");
                    throw new AssertionError();
                }
            }
            System.out.println(resultado);
        }
        return numero;
    }
}
