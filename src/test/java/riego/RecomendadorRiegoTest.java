package riego;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

@DisplayName("RecomendadorRiego: pruebas de caja negra y caja blanca")
class RecomendadorRiegoTest {

    private final RecomendadorRiego recomendador = new RecomendadorRiego();

    private void comprobar(double humedad, double temperatura, boolean lluvia,
                           String hora, RecomendacionRiego esperado) {
        assertEquals(esperado,
                recomendador.recomendarRiego(humedad, temperatura, lluvia, LocalTime.parse(hora)));
    }

    /**
     * Comprueba un caso del documento del Paso 2. La hora puede ser «null» y el
     * resultado esperado puede ser «NullPointerException», como en las tablas del documento.
     */
    private void comprobarCaso(double humedad, double temperatura, boolean lluvia,
                               String hora, String esperado) {
        LocalTime instante = "null".equals(hora) ? null : LocalTime.parse(hora);
        if ("NullPointerException".equals(esperado)) {
            assertThrows(NullPointerException.class,
                    () -> recomendador.recomendarRiego(humedad, temperatura, lluvia, instante));
        } else {
            assertEquals(RecomendacionRiego.valueOf(esperado),
                    recomendador.recomendarRiego(humedad, temperatura, lluvia, instante));
        }
    }

    @ParameterizedTest(name = "{0}: h={1}, t={2}, lluvia={3}, {4} -> {5}")
    @CsvFileSource(resources = "/riego/pairwise.csv", numLinesToSkip = 1)
    @DisplayName("Pairwise: los 130 casos PW-1 a PW-130 del documento")
    void pairwise(String caso, double humedad, double temperatura, boolean lluvia,
                  String hora, String esperado) {
        comprobarCaso(humedad, temperatura, lluvia, hora, esperado);
    }

    @ParameterizedTest(name = "{0}: h={1}, t={2}, lluvia={3}, {4} -> {5}")
    @CsvFileSource(resources = "/riego/each-use.csv", numLinesToSkip = 1)
    @DisplayName("Each use: los 13 casos EU-1 a EU-13 del documento")
    void eachUse(String caso, double humedad, double temperatura, boolean lluvia,
                 String hora, String esperado) {
        comprobarCaso(humedad, temperatura, lluvia, hora, esperado);
    }

    @ParameterizedTest(name = "{0}: h={1}, t={2}, lluvia={3}, {4} -> {5}")
    @CsvFileSource(resources = "/riego/decisiones.csv", numLinesToSkip = 1)
    @DisplayName("Cobertura de decisiones: los 7 casos DC1 a DC7 del documento")
    void decisiones(String caso, double humedad, double temperatura, boolean lluvia,
                    String hora, String esperado) {
        comprobarCaso(humedad, temperatura, lluvia, hora, esperado);
    }

    @ParameterizedTest(name = "{0}: h={1}, t={2}, lluvia={3}, {4} -> {5}")
    @CsvFileSource(resources = "/riego/mcdc.csv", numLinesToSkip = 1)
    @DisplayName("Cobertura MC/DC: los 15 casos del conjunto consolidado del documento")
    void mcdc(String caso, double humedad, double temperatura, boolean lluvia,
              String hora, String esperado) {
        comprobarCaso(humedad, temperatura, lluvia, hora, esperado);
    }

    @Test
    @DisplayName("Límite de la franja: 15:59 está dentro y 16:00 fuera")
    void limiteFinFranja() {
        comprobar(30, 30, false, "15:59", RecomendacionRiego.POSPONER_RIEGO);
        comprobar(30, 30, false, "16:00", RecomendacionRiego.RIEGO_LIGERO);
    }

    @Test
    @DisplayName("Límite de la franja: 11:59 está fuera y 12:00 dentro")
    void limiteInicioFranja() {
        comprobar(5, 30, false, "11:59", RecomendacionRiego.RIEGO_INTENSO);
        comprobar(5, 30, false, "12:00", RecomendacionRiego.RIEGO_CRITICO);
    }

    @Test
    @DisplayName("Límite de humedad: 40 permite regar y 40.1 no")
    void limiteHumedad40() {
        comprobar(40, 30, false, "10:00", RecomendacionRiego.RIEGO_LIGERO);
        comprobar(40.1, 30, false, "10:00", RecomendacionRiego.NO_REGAR);
    }

    @Test
    @DisplayName("Límite de temperatura: 25 no permite regar y 25.1 sí")
    void limiteTemperatura25() {
        comprobar(30, 25, false, "10:00", RecomendacionRiego.NO_REGAR);
        comprobar(30, 25.1, false, "10:00", RecomendacionRiego.RIEGO_LIGERO);
    }

    @Test
    @DisplayName("Límite de drenaje: humedad 60 no drena y 60.1 sí, con temperatura 4.9")
    void limiteDrenaje() {
        comprobar(60, 4.9, false, "10:00", RecomendacionRiego.NO_REGAR);
        comprobar(60.1, 4.9, false, "10:00", RecomendacionRiego.DRENAJE_DE_EMERGENCIA);
    }

    @Test
    @DisplayName("Hora nula lanza NullPointerException (comportamiento actual)")
    void horaNula() {
        assertThrows(NullPointerException.class,
                () -> recomendador.recomendarRiego(30, 30, false, null));
    }
}
