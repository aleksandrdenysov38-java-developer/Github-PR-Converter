public class Main {
    public static void main(String[] args) {
        System.out.println("Converter temperature");

        double fahrenheit = 50;
        double celsius = convFahrenheitToCelsius(fahrenheit);

        System.out.println(fahrenheit + " fahrenheit degree equals " + celsius + " celsius degree");
    }

    private static double convFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }
}
