import java.util.Locale;
import java.util.Scanner;

/**
 * Interfaz de línea de comandos para interactuar con la Calculadora de Notas.
 */
public class CalculadoraNotasCli {

    private final CalculadoraNotas calculadora;
    private final Scanner scanner;

    public CalculadoraNotasCli(CalculadoraNotas calculadora, Scanner scanner) {
        this.calculadora = calculadora;
        this.scanner = scanner;
    }

    /**
     * Inicia el ciclo principal del menú por consola.
     */
    public void iniciar() {
        int opcion = 0;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    System.out.println("Módulo de promedio pendiente.");
                    break;
                case 2:
                    System.out.println("Módulo de aprobación pendiente.");
                    break;
                case 3:
                    System.out.println("Módulo de nota necesaria pendiente.");
                    break;
                case 4:
                    System.out.println("Módulo de clasificación pendiente.");
                    break;
                case 5:
                    System.out.println("Saliendo de la Calculadora de Notas...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
            System.out.println();
        } while (opcion != 5);
    }

    private void mostrarMenu() {
        System.out.println("=== Calculadora de Notas ===");
        System.out.println();
        System.out.println("1. Calcular promedio");
        System.out.println("2. Verificar si aprueba");
        System.out.println("3. Calcular nota necesaria");
        System.out.println("4. Clasificar desempeño");
        System.out.println("5. Salir");
        System.out.println();
    }

    private double leerNota(String mensaje) {
        while (true) {
            double valor = leerDouble(mensaje);
            try {
                calculadora.validarNota(valor);
                return valor;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private double leerPorcentaje(String mensaje) {
        while (true) {
            double valor = leerDouble(mensaje);
            if (valor > 0.0 && valor <= 100.0) {
                return valor;
            }
            System.out.println("Error: el porcentaje debe ser mayor a 0 y máximo 100.");
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número válido (ej. 3.8).");
            }
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }
}
