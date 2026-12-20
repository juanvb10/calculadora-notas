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
                    ejecutarPromedio();
                    break;
                case 2:
                    ejecutarAprobacion();
                    break;
                case 3:
                    ejecutarNotaNecesaria();
                    break;
                case 4:
                    ejecutarClasificacion();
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

    private void ejecutarPromedio() {
        double n1 = leerNota("Ingrese la nota 1: ");
        double n2 = leerNota("Ingrese la nota 2: ");
        double n3 = leerNota("Ingrese la nota 3: ");
        double promedio = calculadora.calcularPromedio(n1, n2, n3);
        System.out.printf(Locale.US, "El promedio del estudiante es: %.1f%n", promedio);
    }

    private void ejecutarAprobacion() {
        double promedio = leerNota("Ingrese el promedio del estudiante: ");
        double notaMinima = leerNota("Ingrese la nota mínima para aprobar: ");
        if (calculadora.verificarAprobacion(promedio, notaMinima)) {
            System.out.println("El estudiante aprueba la asignatura.");
        } else {
            System.out.println("El estudiante reprueba la asignatura.");
        }
    }

    private void ejecutarNotaNecesaria() {
        double notaMinima = leerNota("Ingrese la nota mínima para aprobar: ");
        double notaActual = leerNota("Ingrese la nota actual acumulada: ");
        double porcentajeFaltante = leerPorcentaje("Ingrese el porcentaje faltante (ej. 30 para 30%): ");

        double necesaria = calculadora.calcularNotaNecesaria(notaMinima, notaActual, porcentajeFaltante);
        System.out.printf(Locale.US, "La nota necesaria en la evaluación final es: %.1f%n", necesaria);
        if (necesaria <= 0.0) {
            System.out.println("Nota: ya superó la nota mínima con el acumulado actual.");
        } else if (necesaria > CalculadoraNotas.NOTA_MAXIMA_ESCALA) {
            System.out.println("Nota: supera el máximo de la escala (5.0); no alcanza matemáticamente.");
        }
    }

    private void ejecutarClasificacion() {
        double nota = leerNota("Ingrese la nota o promedio a clasificar: ");
        String desempeno = calculadora.clasificarDesempeno(nota);
        System.out.println("Desempeño: " + desempeno);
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
