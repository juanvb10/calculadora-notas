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

    /**
     * Módulo 3: Calcula la nota necesaria en la evaluación final para alcanzar
     * la nota mínima de aprobación.
     *
     * @param notaMinima         nota mínima requerida para aprobar [0.0, 5.0]
     * @param notaActual         nota acumulada actual [0.0, 5.0]
     * @param porcentajeFaltante porcentaje faltante (acepta 0-100 o 0.0-1.0)
     * @return nota necesaria en la evaluación final
     */
    public double calcularNotaNecesaria(double notaMinima, double notaActual, double porcentajeFaltante) {
        validarNota(notaMinima);
        validarNota(notaActual);

        double fraccionFaltante = normalizarPorcentaje(porcentajeFaltante);
        return (notaMinima - notaActual) / fraccionFaltante;
    }

    private double normalizarPorcentaje(double porcentaje) {
        if (Double.isNaN(porcentaje) || porcentaje <= 0.0 || porcentaje > 100.0) {
            throw new IllegalArgumentException("El porcentaje faltante debe ser mayor a 0 y máximo 100.");
        }
        return porcentaje > 1.0 ? porcentaje / 100.0 : porcentaje;
    }

    /**
     * Módulo 4: Clasifica el desempeño académico según la escala institucional.
     *
     * @param nota promedio o nota final en escala [0.0, 5.0]
     * @return "Bajo", "Básico", "Alto" o "Superior"
     */
    public String clasificarDesempeno(double nota) {
        validarNota(nota);
        if (nota < 3.0) {
            return "Bajo";
        }
        if (nota < 4.0) {
            return "Básico";
        }
        if (nota < 4.6) {
            return "Alto";
        }
        return "Superior";
    }
}
