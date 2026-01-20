import java.util.Scanner;

class Calculator{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        float x= sc.nextInt();
        float y= sc.nextInt();
        float a=x+y;
        float b=x-y;
        float c=x*y;
        float d=x%y;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}

