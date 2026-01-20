import java.util.Scanner;
public class fun4 {
    static float calculator(float a ,float b){
        return a+b;

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        float a= sc.nextFloat();
        float b= sc.nextFloat();

        System.out.println("Addition = " + calculator(a, b));

        sc.close();
    }
}
