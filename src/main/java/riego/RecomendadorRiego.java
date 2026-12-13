package riego;

import java.time.LocalTime;

/**
 * Genera la recomendación de riego de un invernadero a partir de la humedad
 * del suelo, la temperatura, la previsión de lluvia y la hora local.
 *
 * <p>La clase no tiene estado ni depende de ninguna interfaz de usuario, por lo
 * que puede probarse directamente.</p>
 *
 * <p>Las reglas se evalúan en este orden y se devuelve la primera que se cumple:</p>
 * <ol>
 *   <li>Drenaje de emergencia: humedad &gt; 60 y temperatura &lt; 5.</li>
 *   <li>Riego crítico: en franja de máxima insolación y humedad &lt; 10.</li>
 *   <li>No regar: humedad &lt; 40 y previsión de lluvia.</li>
 *   <li>No regar: temperatura &lt;= 25, o previsión de lluvia, o humedad &gt; 40.</li>
 *   <li>Posponer riego: en franja de máxima insolación.</li>
 *   <li>Riego intenso: humedad &lt; 20.</li>
 *   <li>Riego ligero: en cualquier otro caso.</li>
 * </ol>
 */
public class RecomendadorRiego {

    /** Inicio de la franja de máxima insolación (incluido). */
    static final LocalTime INICIO_FRANJA = LocalTime.of(12, 0);

    /** Fin de la franja de máxima insolación (excluido). */
    static final LocalTime FIN_FRANJA = LocalTime.of(16, 0);

    /**
     * Calcula la recomendación de riego.
     *
     * @param humedad         humedad del suelo en porcentaje, entre 0 y 100
     * @param temperatura     temperatura ambiente en grados centígrados
     * @param previsionLluvia {@code true} si se espera lluvia en las próximas 24 horas
     * @param hora            hora local (no nula)
     * @return la recomendación de riego
     */
    public RecomendacionRiego recomendarRiego(double humedad, double temperatura,
                                              boolean previsionLluvia, LocalTime hora) {
        if (humedad > 60 && temperatura < 5) {
            return RecomendacionRiego.DRENAJE_DE_EMERGENCIA;
        }

        boolean enFranja = esFranjaMaximaInsolacion(hora);

        if (enFranja && humedad < 10) {
            return RecomendacionRiego.RIEGO_CRITICO;
        }

        if (humedad < 40 && previsionLluvia) {
            return RecomendacionRiego.NO_REGAR;
        }

        if (temperatura <= 25 || previsionLluvia || humedad > 40) {
            return RecomendacionRiego.NO_REGAR;
        }

        if (enFranja) {
            return RecomendacionRiego.POSPONER_RIEGO;
        }

        if (humedad < 20) {
            return RecomendacionRiego.RIEGO_INTENSO;
        }

        return RecomendacionRiego.RIEGO_LIGERO;
    }

    /**
     * Indica si la hora está en la franja de máxima insolación, es decir,
     * si 12:00 &lt;= hora &lt; 16:00.
     */
    private boolean esFranjaMaximaInsolacion(LocalTime hora) {
        return !hora.isBefore(INICIO_FRANJA) && hora.isBefore(FIN_FRANJA);
    }
}
