public class CtoFTableDisplay {

    public static void main(String[] args) {
        System.out.printf("%-10s %-10s%n", "Celsius", "Fahrenheit");
        System.out.println("-------------------------");

        for (double c = -100.0; c <= 100.0; c += 1.0) {
            double f = CtoF(c);
            System.out.printf("%-10.2f %-10.2f%n", c, f);
        }
    }

    // Method to convert Celsius to Fahrenheit
    public static double CtoF(double Celsius) {
        return (Celsius * 9.0 / 5.0) + 32.0;
    }
}

