import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
       // Scanner random = new random;
        int resto =0;
        int supMedia=0;
        int total=0;
        int media=0;
        int menor=10;
        int mayor=0;
        int impar=0;
        int par=0;
        int cantArray=0;
        int cantNum = 0;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.println("Introduzcz la cantidad de numeros que desea generar (entre 5 y 15 numeros)");
            cantNum = teclado.nextInt();
        } while (cantNum<5 || cantNum>15);
        cantNum=cantArray;
        int[] numeros = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        System.out.print("Números: ");
        for (int i=0;i< numeros.length;i++){
            System.out.print(numeros[i] + ", ");
        }
        System.out.println(" ");
        for (int i = 0; i < numeros.length;i++){
            resto= numeros[i]%2;
            if (resto==0){
                par++;
            } else {
                impar++;
            }
        }
        System.out.println("Pares: " + par);
        System.out.println("Impares: " + impar);
        for (int i=0;i< numeros.length;i++){
            if(numeros[i]>mayor) {
                mayor = numeros[i];
            }
        }
        System.out.println("Mayor: " + mayor);
        for (int i=0;i< numeros.length;i++){
            if(numeros[i]<menor) {
                menor = numeros[i];
            }
        }
        System.out.println("Menor: " + menor);
        for (int i=0;i< numeros.length;i++){
            total+=numeros[i];
        }
        media=total/2;
        System.out.println("Media: " + media);
        for (int i=0;i< numeros.length;i++){
            if (numeros[i]>media){
                supMedia++;
            }
        }
        System.out.println("Números superiores a la media: " + supMedia);


    }
}
