import java.util.Scanner;

public class t219 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();

        if (marks >= 90 && marks <= 100)
            System.out.println("Grade A");
        else if (marks >= 75)
            System.out.println("Grade B");
        else if (marks >= 60)
            System.out.println("Grade C");
        else if (marks >= 35)
            System.out.println("Grade D");
        else if (marks >= 0)
            System.out.println("Fail");
        else
            System.out.println("Invalid Marks");
    }
}

