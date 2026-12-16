import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        int vocales = 0;
        int espacios = 0;
        String letra = "";
        Scanner teclado = new Scanner(System.in);
        int longitud = 0;
        String frase = "lol";
        do {
            System.out.print("Introduzca una frase: ");
            frase = teclado.nextLine();
            longitud = frase.length();
        } while (longitud < 10);
        System.out.println("Mayúsculas: " + frase.toUpperCase());
        if (frase.indexOf(Integer.parseInt("a"))){
            vocales++;
        } else if (frase.indexOf("e")) {
            vocales++;
        }

    }
}