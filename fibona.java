import java.util.*;
public class fibona{
    public static int fibonacciMemoization(int n, int arr[]){
        if (n==0 || n==1){
            return n;
        }
        if (arr[n] != 0){
            return arr[n];
        }

        arr [n]=fibonacciMemoization(n-1, arr) +fibonacciMemoization(n-2, arr);
        return arr[n];
    }

    public static int fibonacciTabulation(int n){
        int arr[] = new int[n+1];

        if(n==0) return 0;

        arr[0] = 0;
        arr[1] = 1;
        for (int i=2; i<=n; i++){
            arr[i] = arr[i-1] + arr[i-2];
        }
        return arr[n];
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int arr[] = new int[n+1];
        int result = fibonacciMemoization(n, arr);
        int result2 = fibonacciTabulation(n);
        System.out.println("The " + n + "th Fibonacci number is: " + result+" & "+result2);
        sc.close();
    }
}
