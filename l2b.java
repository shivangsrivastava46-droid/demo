import java.util.Scanner;

public class l2b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input in cm
        double base = sc.nextDouble();
        double height = sc.nextDouble();

        // Area in square centimeters
        double areaCm = 0.5 * base * height;

        // Convert cm to inches (1 inch = 2.54 cm)
        double baseInches = base / 2.54;
        double heightInches = height / 2.54;

        // Area in square inches
        double areaInches = 0.5 * baseInches * heightInches;

        System.out.println("The Area of the triangle in sq in is " 
                + areaInches + " and sq cm is " + areaCm);

        sc.close();
    }
}