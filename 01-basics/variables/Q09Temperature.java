// Q9. Q09Temperature
// Convert a temperature from Celsius to Fahrenheit.

public class Q09Temperature {
    public static void main(String[] args) {
        double temperatureInCelsius = 37;
        double temperatureInFahrenheit = (temperatureInCelsius * (9.0 / 5)) + 32;
        System.out.printf("Temperature in Celsius = %.2f°C%n", temperatureInCelsius);
        System.out.println("After Conversion:");
        System.out.printf("Temperature in Fahrenheit = %.2f°F%n", temperatureInFahrenheit);
    }
}
// Output
// Temperature in Celsius = 37.00°C
// After Conversion:
// Temperature in Fahrenheit = 98.60°F