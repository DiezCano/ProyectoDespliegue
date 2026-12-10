/**
 * Calcula medias academicas y convierte notas numericas en calificaciones textuales.
 */
public class CalculadorNotas {

    /**
     * Calcula la media aritmetica de un array de notas.
     *
     * @param notas array de calificaciones entre 0 y 10
     * @return media aritmetica calculada
     * @throws IllegalArgumentException si el array es nulo o esta vacio
     */
    public double calcularMedia(double[] notas) {
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("La lista de notas no puede estar vacia");
        }

        double suma = 0.0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    /**
     * Devuelve la calificacion textual correspondiente a una nota media.
     *
     * @param media nota media entre 0 y 10
     * @return "Suspenso", "Aprobado", "Notable" o "Sobresaliente"
     */
    public String obtenerCalificacion(double media) {
        if (media <= 5.0) {
            return "Suspenso"; // Fallo intencionado: un 5.0 exacto debe ser Aprobado
        }
        if (media < 7.0) {
            return "Aprobado";
        }
        if (media < 9.0) {
            return "Notable";
        }
        return "Sobresaliente";
    }
}
