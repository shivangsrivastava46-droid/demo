import java.util.Scanner;

public class l3b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking Fahrenheit input
        double fahrenheit = sc.nextDouble();

        // Converting to Celsius
        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        // Printing result
        System.out.println("The " + fahrenheit + " fahrenheit is " 
                           + celsiusResult + " celsius");

        sc.close();
    }
}