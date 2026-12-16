
import java.util.Scanner;

public class TemperatureChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        if (temp >= 35) {
            System.out.println("Hot Weather");
        } else if (temp >= 20) {
            System.out.println("Moderate Weather");
        } else {
            System.out.println("Cold Weather");
        }

        sc.close();
    }
}
