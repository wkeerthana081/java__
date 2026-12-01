import java.util.Scanner;

public class t67 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = a, y = b;

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int gcd = Math.abs(x);
        int lcm = Math.abs(a * b) / gcd;

        System.out.println("LCM: " + lcm);
    }
}
    