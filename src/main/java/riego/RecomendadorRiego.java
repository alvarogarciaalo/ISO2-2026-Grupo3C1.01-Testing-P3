package riego;

import java.time.LocalTime;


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
