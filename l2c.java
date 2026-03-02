import java.util.Scanner;

public class l2c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read perimeter from user
        double perimeter = sc.nextDouble();

        // Calculate side of square
        double side = perimeter / 4;

        // Print result
        System.out.println("The length of the side is " + side + 
                           " whose perimeter is " + perimeter);

        sc.close();
    }
}