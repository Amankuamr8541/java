import java.util.Scanner;
public class loop2 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the num" + ":");
        int n= sc.nextInt();
       int i=0;
        do {
            System.out.println(i);
            i++;
        } while(i<=5);

    }
}
