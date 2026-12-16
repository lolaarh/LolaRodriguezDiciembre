import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        int existe= 0;
        double mayor = 0;
        String productoMayor = "";
        double total = 0;
        Scanner teclado = new Scanner(System.in);
        String[] productos = {"Teclado", "Raton", "Monitor",
                "Impresora", "Altavoces"};
        double[] precios = {25.5, 15.0, 180.0, 95.0, 40.0};
        System.out.println("LISTADO DE PRODUCTOS");
        for (int i=0; i < productos.length;i++){
            System.out.println(productos[i] + ": " + precios[i] + " €");

        }
        System.out.print("Introduzca un producto:");
        String buscar = teclado.nextLine();
        for (int i=0; i < productos.length;i++){
            if (productos[i].equalsIgnoreCase(buscar)){
                System.out.println("Precio: " + precios[i]);
                existe=1;
            }
        }
        if (existe==0){
            System.out.println("No disponemos de ese producto");
        }
        for (int i=0; i < productos.length;i++){
            if (precios[i]>mayor){
                mayor=precios[i];
                productoMayor=productos[i];
            }
        }
        System.out.println("Producto más caro: " + productoMayor);
        for (int i=0; i < precios.length;i++){
            total+=precios[i];
        }
        System.out.println("Suma de precios: " + total + " €");
    }
}
