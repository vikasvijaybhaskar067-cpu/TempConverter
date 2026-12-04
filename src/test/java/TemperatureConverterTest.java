import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureConverterTest {

    @Test
    void convertsFreezingPointToFahrenheit() {
        assertEquals(
                32.0,
                TemperatureConverter.convertCelsiusToFahrenheit(0.0),
                0.001
        );
    }

    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(
                200.0,
                TemperatureConverter.convertCelsiusToFahrenheit(100.0),
                0.001
        );
    }

    @Test
    void convertsNegativeCelsiusToFahrenheit() {
        assertEquals(
                -40.0,
                TemperatureConverter.convertCelsiusToFahrenheit(-40.0),
                0.001
        );
    }

    @Test
    void convertsFreezingPointToCelsius() {
        assertEquals(
                0.0,
                TemperatureConverter.convertFahrenheitToCelsius(32.0),
                0.001
        );
    }

    @Test
    void convertsBoilingPointToCelsius() {
        assertEquals(
                100.0,
                TemperatureConverter.convertFahrenheitToCelsius(212.0),
                0.001
        );
    }

    @Test
    void convertsNegativeFahrenheitToCelsius() {
        assertEquals(
                -40.0,
                TemperatureConverter.convertFahrenheitToCelsius(-40.0),
                0.001
        );
    }

    @Test
    void convertsZeroCelsiusToKelvin() {
        assertEquals(
                273.15,
                TemperatureConverter.convertCelsiusToKelvin(0.0),
                0.001
        );
    }

    @Test
    void convertsBoilingPointToKelvin() {
        assertEquals(
                373.15,
                TemperatureConverter.convertCelsiusToKelvin(100.0),
                0.001
        );
    }

    @Test
    void convertsAbsoluteZeroToKelvin() {
        assertEquals(
                0.0,
                TemperatureConverter.convertCelsiusToKelvin(-273.15),
                0.001
        );
    }
}