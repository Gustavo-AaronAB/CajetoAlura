import java.util.Scanner;

public class Cajero {
   public static void main(String[] args) {

        String nombre = "Tony Stark";
        String tipoCuenta = "Corriente";
        double Saldo = 1599.99;

        Scanner teclado = new Scanner(System.in);
        System.out.println("==================================");
        System.out.println("Cliente: " + nombre);
        System.out.println("Tipo de Cuenta: " + tipoCuenta);
        System.out.println("Saldo: $" + Saldo);
        System.out.println("Su Saldo es: $" + Saldo);
        System.out.println("================================");
        int opcion = 0;

        while (opcion != 9) {

            System.out.println("Digite la opcion deseada: ");
            System.out.println("1. Consultar Saldo: ");
            System.out.println("2. Retirar Efectivo: ");
            System.out.println("3. Realizar Deposito: ");
            System.out.println("9. Salir");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tu saldo es de: $" + Saldo);
                    break;
                case 2:
                    System.out.print("Monto a retirar : ");
                    double retirado = teclado.nextDouble();
                    if (retirado <= Saldo && retirado > 0) {
                        Saldo = Saldo - retirado;
                        System.out.println("Retiro exitoso, Su saldo actual es: $" + Saldo);
                    } else {
                        System.out.println("Saldo insuficiente");
                    }
                    break;
                case 3:
                    System.out.print("Monto a Depositar : $");
                    double depositado = teclado.nextDouble();
                    if (depositado > 0) {
                        Saldo = Saldo + depositado;
                        System.out.println("Deposito exitoso, Su saldo actual es: $" + Saldo);
                    } else {
                        System.out.println("Error, Monto invalido");
                    }
                    break;
                case 9:
                    System.out.println("Gracias por usar nuestos servicios, vuelva pronto.");
                    break;
                default:
                    System.out.println("Opcion invalida, vuelva a intentar. ");
            }


        }
        teclado.close();


    }
}
