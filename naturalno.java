import java.util.Scanner;

class naturalno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int i = 1;

        if (n > 0) {
            do {
                System.out.println(i);
                i++;
            } while (i <= n);
        }
    }
}