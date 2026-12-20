/**
 * Contiene la lógica de cálculo académico para la Calculadora de Notas
 * sobre una escala de 0.0 a 5.0.
 */
public class CalculadoraNotas {

    public static final double NOTA_MINIMA_ESCALA = 0.0;
    public static final double NOTA_MAXIMA_ESCALA = 5.0;

    /**
     * Valida que una nota se encuentre dentro de la escala [0.0, 5.0].
     *
     * @param nota valor numérico a validar
     */
    public void validarNota(double nota) {
        if (Double.isNaN(nota) || nota < NOTA_MINIMA_ESCALA || nota > NOTA_MAXIMA_ESCALA) {
            throw new IllegalArgumentException(
                "La nota debe estar entre " + NOTA_MINIMA_ESCALA + " y " + NOTA_MAXIMA_ESCALA + "."
            );
        }
    }

    /**
     * Módulo 1: Calcula el promedio aritmético de una o más notas.
     *
     * @param notas arreglo o varargs de notas en escala [0.0, 5.0]
     * @return promedio de las notas
     */
    public double calcularPromedio(double... notas) {
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("Debe ingresar al menos una nota.");
        }
        double suma = 0.0;
        for (double nota : notas) {
            validarNota(nota);
            suma += nota;
        }
        return suma / notas.length;
    }

    /**
     * Módulo 2: Determina si el promedio cumple o supera la nota mínima de aprobación.
     *
     * @param promedio   promedio obtenido por el estudiante
     * @param notaMinima nota mínima requerida para aprobar
     * @return true si aprueba, false si reprueba
     */
    public boolean verificarAprobacion(double promedio, double notaMinima) {
        validarNota(promedio);
        validarNota(notaMinima);
        return promedio >= notaMinima;
    }
}
