//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConversorMoneda conversor = new ConversorMoneda();
        int opcion;

        do {
            Menu.exibirMenu();
            opcion = scanner.nextInt();

            try {
                switch (opcion) {
                    case 1 -> convertir(scanner, conversor, "USD", "ARS");
                    case 2 -> convertir(scanner, conversor, "ARS", "USD");
                    case 3 -> convertir(scanner, conversor, "USD", "BRL");
                    case 4 -> convertir(scanner, conversor, "BRL", "USD");
                    case 5 -> convertir(scanner, conversor, "USD", "COP");
                    case 6 -> convertir(scanner, conversor, "COP", "USD");
                    case 7 -> System.out.println("Gracias por usar el conversor. ¡Hasta luego!");
                    default -> System.out.println("Opción inválida, intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error al realizar la conversión: " + e.getMessage());
            }

        } while (opcion != 7);

        scanner.close();
    }

    private static void convertir(Scanner scanner, ConversorMoneda conversor,
                                  String origen, String destino) throws Exception {
        System.out.printf("Ingrese la cantidad en %s: ", origen);
        double cantidad = scanner.nextDouble();
        double resultado = conversor.convertir(origen, destino, cantidad);
        System.out.printf("Resultado: %.2f %s%n", resultado, destino);
    }
}