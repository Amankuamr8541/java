import java.util.Scanner;
public class conditional1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mark's : ");
        int marks = sc.nextInt();
        if (marks >= 98)
            System.out.println("Grade + A+");
        else if (marks >= 90)
            System.out.println("Grade + A");
        else if (marks >= 80)
            System.out.println("Grade + B+");
        else if (marks >= 70)
            System.out.println("Grade + c+");
        else if (marks >= 60)
            System.out.println("Grade + c");
        else if (marks >= 50)
            System.out.println("Grade + D+");
        else if (marks >= 40)
            System.out.println("Grade + D");

        else
            System.out.println("Fail");
    }
}

