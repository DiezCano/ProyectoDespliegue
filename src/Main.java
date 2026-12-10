/**
 * Punto de entrada de la aplicacion de notas en parejas.
 */
public class Main {

    /**
     * Ejecuta una demostracion por consola del boletin de notas.
     *
     * @param args argumentos de linea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        CalculadorNotas calculador = new CalculadorNotas();
        BoletinAlumno boletin = new BoletinAlumno(calculador);

        double[] notas = {6.5, 8.0, 7.5};
        System.out.println(boletin.generarResumen("Ana", notas));
    }
}


