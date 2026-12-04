public class TemperatureConverter {

    private static final double FAHRENHEIT_OFFSET = 32.0;
    private static final double CELSIUS_TO_KELVIN_OFFSET = 273.15;

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + FAHRENHEIT_OFFSET;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - FAHRENHEIT_OFFSET) * 5.0 / 9.0;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + CELSIUS_TO_KELVIN_OFFSET;
    }
}