import java.util.Scanner;

public class t35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");

        int choice = sc.nextInt();
        double price = 0;

        switch (choice) {
            case 1: price = 1000; break;
            case 2: price = 500; break;
            case 3: price = 200; break;
            default:
                System.out.println("Invalid category");
                return;
        }

        System.out.println("Final Bill: " + price);
    }
}

