import java.util.Scanner;
public class arr2 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Size of array:");
        int n= sc.nextInt();

        int[] arr= new int[n];
        int[] arr1= new int[n];
        int[] sum= new int[n];

        System.out.println("Enter the element of ist arr  :");
        for(int i=0; i<n;i++)
        {
           arr[i]=sc.nextInt();

        }

        System.out.println("Enter the element of 2nd element :");
        for(int i=0; i<n;i++)
        {
            arr1[i]=sc.nextInt();

        }

        System.out.println( "sum :");
        for ( int i = 0; i <n ; i++) {
            sum[i]=arr1[i]+arr[i] ;
        }

        System.out.println("Array Element");
        for( int i=0; i<n;i++){
            System.out.print(sum[i] +" ");
        }



    }
}