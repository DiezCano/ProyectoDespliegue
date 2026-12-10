public class CalculadorNotas {

    public double calcularMedia(double[] notas) {
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("El array de notas no puede estar vacío.");
        }

        double suma = 0.0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    public String obtenerCalificacion(double nota) {
        if (nota < 5.0) {
            return "Suspenso";
        }
        if (nota < 7.0) {
            return "Aprobado";
        }
        if (nota < 9.0) {
            return "Notable";
        }
        return "Sobresaliente";
    }
}