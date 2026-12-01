import java.util.Scanner;

public class t215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age >= 18){
            System.out.println("eligible to vote");
        }
        else{
            System.out.println("not eligible");
        }
    }
}
