import java.util.Scanner;
public class fun3 {
     static void calculator(float a ,float b){

         System.out.println(a+b);
         System.out.println(a-b);
         System.out.println(a*b);
         System.out.println(a/b);
         System.out.println(a%b);



     }
     public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         float a= sc.nextFloat();
         float b= sc.nextFloat();

         calculator(a,b);

     }
}
