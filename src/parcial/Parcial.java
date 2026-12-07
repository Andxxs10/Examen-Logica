package parcial;
import java.util.Scanner;

public class Parcial {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double valorCompra = leerValorPositivo("Ingrese el valor de la compra: ");

        System.out.print("Ingrese la cantidad de productos: ");
        int cantidadProductos = entrada.nextInt();

      
        while (cantidadProductos <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que cero.");
            System.out.print("Ingrese nuevamente la cantidad: ");
            cantidadProductos = entrada.nextInt();
        }   
      
        double descuento = calcularDescuento(valorCompra);
        double valorFinal = calcularValorFinal(valorCompra, descuento);
        String tipoCompra = clasificarCompra(cantidadProductos);
        System.out.println("La compra suya es la siguiente");
        System.out.println("Valor de compra: $" + valorCompra);
        System.out.println("Descuento : $" + descuento);
        System.out.println("Valor a pagar: $" + valorFinal);
        System.out.println("Tipo de compra: " + tipoCompra);

        entrada.close();
    }

   
    public static double leerValorPositivo(String mensaje) {

        Scanner entrada = new Scanner(System.in);

        double valor;

        System.out.print(mensaje);
        valor = entrada.nextDouble();

        while (valor <= 0) {
            System.out.println("Error: el valor debe ser mayor que cero.");
            System.out.print(mensaje);
            valor = entrada.nextDouble();
        }

        return valor;
    }
    
    public static double calcularDescuento(double valorCompra) {  // le puse double porque ingresa el valores con puntos

        double descuento;

        if (valorCompra >= 100000) { // en esta parte esta la la logica de cuando se aplica el descuento
            descuento = valorCompra * 0.10;
        } else {
            descuento = 0;
        }

        return descuento;
    }

    public static double calcularValorFinal(double valorCompra, double descuento) {

        double valorFinal = valorCompra - descuento;

        return valorFinal;
    }

    public static String clasificarCompra(int cantidadProductos) {

        if (cantidadProductos >= 5) {
            return "Compra grande";
        } else {
            return "Compra pequeña";
        }
    }
}

