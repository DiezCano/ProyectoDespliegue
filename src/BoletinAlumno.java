/**
 * Genera el resumen academico de un alumno a partir de sus notas.
 */
public class BoletinAlumno {

    private final CalculadorNotas calculador;

    /**
     * Crea un boletin usando el calculador de notas indicado.
     *
     * @param calculador instancia de {@link CalculadorNotas}
     */
    public BoletinAlumno(CalculadorNotas calculador) {
        if (calculador == null) {
            throw new IllegalArgumentException("El calculador de notas no puede ser nulo");
        }
        this.calculador = calculador;
    }

    /**
     * Construye una linea de resumen con el nombre, la media y la calificacion.
     *
     * @param nombreAlumno nombre del alumno
     * @param notas array de calificaciones entre 0 y 10
     * @return texto formateado con el resultado del alumno
     */
    public String generarResumen(String nombreAlumno, double[] notas) {
        String nombreLimpio = (nombreAlumno == null || nombreAlumno.isBlank())
                ? "Alumno sin nombre"
                : nombreAlumno.trim();
        double media = calculador.calcularMedia(notas);
        String calificacion = calculador.obtenerCalificacion(media);

        return String.format("%s -> Media: %.2f (%s)", nombreLimpio, media, calificacion);
    }
}
