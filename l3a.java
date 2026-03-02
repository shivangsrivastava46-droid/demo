import java.util.Scanner;

public class l3a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking Celsius input
        double celsius = sc.nextDouble();

        // Converting to Fahrenheit
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // Printing result
        System.out.println("The " + celsius + " celsius is " 
                           + fahrenheitResult + " fahrenheit");

        sc.close();
    }
}