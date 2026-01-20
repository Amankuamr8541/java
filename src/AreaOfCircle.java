import java.util.Scanner;
 public class AreaOfCircle {
     public static void main(String[] args)
     {
         double pi = 3.14;
         Scanner sc= new Scanner(System.in);
         float radius = sc.nextFloat();
         double area= (pi*radius*radius);
         System.out.println(area);

     }
}
