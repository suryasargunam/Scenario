package scenario;
import java.util.*;

public class Movieticket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age");
        int age = sc.nextInt();

        int ticketPrice;   // variable to store price

        if (age < 13) {
            ticketPrice = 150;
        }
        else if (age >= 13 && age < 18) {
            ticketPrice = 200;
        }
        else if (age >= 18) {
            ticketPrice = 300;
        }
        else {
            System.out.println("Invalid age");
            return;   // stop program execution
        }

        // Print only once
        System.out.println("The ticket price is " + ticketPrice);

        sc.close();
    }
}
