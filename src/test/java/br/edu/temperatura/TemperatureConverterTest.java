package br.edu.temperatura;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemperatureConverterTest {

    private static final double DELTA = 0.0001;

    private final TemperatureConverter converter = new TemperatureConverter();

    @Test
    void fahrenheitToCelsiusPontoDeEbulicao() {
        assertEquals(100.0, converter.fahrenheitToCelsius(212.0), DELTA);
    }

    @Test
    void fahrenheitToCelsiusPontoDeCongelamento() {
        assertEquals(0.0, converter.fahrenheitToCelsius(32.0), DELTA);
    }

    @Test
    void celsiusToFahrenheitTemperaturaCorporal() {
        assertEquals(98.6, converter.celsiusToFahrenheit(37.0), DELTA);
    }

    @Test
    void celsiusToFahrenheitMenosQuarentaEhIgualNasDuasEscalas() {
        assertEquals(-40.0, converter.celsiusToFahrenheit(-40.0), DELTA);
    }
}
