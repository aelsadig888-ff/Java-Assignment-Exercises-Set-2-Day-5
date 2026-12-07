import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Q21: Count down from a number to 0
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        while (number >= 0) {
            System.out.print(number + " ");
            number--;
        }

        System.out.println("\n");

        // Q22: Calculate sum until user enters 0
        int sum = 0;
        int value;

        System.out.println("Enter numbers (0 to stop):");
        value = input.nextInt();

        while (value != 0) {
            sum += value;
            value = input.nextInt();
        }

        System.out.println("Total sum = " + sum);

        // Q23: Password checking
        input.nextLine();

        String password;

        System.out.print("Enter password: ");
        password = input.nextLine();

        while (!password.equals("Java123")) {
            System.out.println("Wrong password!");
            System.out.print("Try again: ");
            password = input.nextLine();
        }

        System.out.println("Correct password! Access granted.");

        input.close();
    }
}