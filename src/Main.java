public class Main {
    public static void main(String[] args) {
        System.out.println("Converter temperature");

        double fahrenheit = 50;
        double cls = 18;
        double celsius = convFahrenheitToCelsius(fahrenheit);
        double frt = convClsToFrt(cls);

        System.out.println(fahrenheit + " fahrenheit degree equals " + celsius + " celsius degree");
        System.out.println(cls + " celsius degree equals " + frt + " fahrenheit degree");
    }

    private static double convFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    private static double convClsToFrt(double cls) {
        return cls * 1.8 + 32;
    }
}
