import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Hashira Project!");
        System.out.println("Enter 1 for Test Case 1");
        System.out.println("Enter 2 for Test Case 2");
        int choice = sc.nextInt();

        if (choice == 1) {
            TestCase1.main(null);  // call TestCase1
        } else if (choice == 2) {
            TestCase2.main(null);  // call TestCase2
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
