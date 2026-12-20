import java.util.Scanner;

/**
 * Punto de entrada de la aplicación Calculadora de Notas.
 */
public class Main {
    public static void main(String[] args) {
        CalculadoraNotas calculadora = new CalculadoraNotas();
        try (Scanner scanner = new Scanner(System.in)) {
            CalculadoraNotasCli cli = new CalculadoraNotasCli(calculadora, scanner);
            cli.iniciar();
        }
    }
}
