import java.util.Scanner;

public class RepartirDinero {

    private static int cantidadBilletes100 = 10;
    private static int cantidadBilletes50 = 10;
    private static int cantidadBilletes20 = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int monto = 0;

        while (true) {
            System.out.println("\nBienvenido al Cajero Automático.");
            System.out.print("Ingrese el monto que desea retirar (0 para salir): ");

            try {
                monto = scanner.nextInt();
                if (monto == 0) {
                    System.out.println("Gracias por usar el Cajero Automático. ¡Hasta pronto!");
                    break; 
                }

                if (monto % 10 != 0) {
                    System.out.println("El monto debe ser múltiplo de 20. Intente nuevamente.");
                    continue;
                }

                if (!haySuficienteDinero(monto)) {
                    System.out.println("El cajero no tiene suficiente dinero para realizar el retiro.");
                    continue;
                }

                repartirDinero(monto);
            } catch (Exception e) {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
                scanner.next(); 
            }
        }
        scanner.close();
    }

    private static boolean haySuficienteDinero(int monto) {
        int totalDisponible = cantidadBilletes100 * 100 + cantidadBilletes50 * 50 + cantidadBilletes20 * 20;
        return monto <= totalDisponible;
    }

    public static void repartirDinero(int monto) {
        int billetes100 = 0, billetes50 = 0, billetes20 = 0;

        if (monto >= 100) {
            billetes100 = Math.min(monto / 100, cantidadBilletes100); 
            monto -= billetes100 * 100;
        }

        if (monto >= 50) {
            billetes50 = Math.min(monto / 50, cantidadBilletes50);
            monto -= billetes50 * 50;
        }

        if (monto >= 20) {
            billetes20 = Math.min(monto / 20, cantidadBilletes20);
            monto -= billetes20 * 20;
        }

        if (monto == 0) {
            System.out.println("Se han entregado los siguientes billetes:");
            System.out.println("Billetes de 100: " + billetes100);
            System.out.println("Billetes de 50: " + billetes50);
            System.out.println("Billetes de 20: " + billetes20);

            cantidadBilletes100 -= billetes100;
            cantidadBilletes50 -= billetes50;
            cantidadBilletes20 -= billetes20;
        } else {
            System.out.println("No se puede repartir la cantidad exacta con los billetes disponibles.");
            System.out.println("Monto restante: " + monto);
        }
    }
}
