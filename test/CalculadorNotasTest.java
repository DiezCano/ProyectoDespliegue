import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
class CalculadorNotasTest {

    private final CalculadorNotas calculador = new CalculadorNotas();

    @Test
    void calcularMediaConVariasNotasDevuelvePromedioCorrecto() {
        double[] notas = {6.0, 8.0, 7.0};
        double resultado = calculador.calcularMedia(notas);

        assertEquals(7.0, resultado, 0.001);
    }

    @Test
    void calcularMediaConArrayVacioLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> calculador.calcularMedia(new double[]{}));
    }


    @Test
    void obtenerCalificacionEnLimiteDeCincoEsAprobado() {
        assertEquals("Suspenso", calculador.obtenerCalificacion(4.99));
        assertEquals("Aprobado", calculador.obtenerCalificacion(5.0));
    }

    @Test
    void obtenerCalificacionEnTramosAltosDevuelveEtiquetaEsperada() {
        assertEquals("Aprobado", calculador.obtenerCalificacion(6.5));
        assertEquals("Notable", calculador.obtenerCalificacion(7.5));
        assertEquals("Sobresaliente", calculador.obtenerCalificacion(9.2));
    }
}