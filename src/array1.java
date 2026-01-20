import java.util.Scanner;
public class array1 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of an array :");
        int n =sc.nextInt();
        int i=0;
        int[] arr=new int[n];

        System.out.println("Enter the element of arr :");
        for( i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Element are : ");
        for( i=0; i<n; i++)
        {
            System.out.println(arr[i] + " ");
        }
    }
}
