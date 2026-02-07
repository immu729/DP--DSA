import java.util.*;

public class climbStr {

    //meoization
    public static int clmb(int n, int arr[]){
        if(n==0){// base case way stay at 0th stair
            return 1;
        }
        if(n<0){// base case if we go below 0th stair bcz "climb(n-2)"
            return 0;
        }
        if(arr[n] != -1){ // bcz we have filled the array with -1
            return arr[n];
        }
        arr[n] = clmb(n-1, arr) + clmb (n-2, arr);
        return arr[n];
    }

    //tabulation
    public static int clmbTab(int n){
        int arr[]= new int[n+1];

        arr[0]=1;
        if(arr[n]<0) return -1;

        for(int i=2; i<=n; i++){
            arr[i] = arr[i-1] + arr[i-2];
        }   
        return arr[n];
    }   


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of stairs: ");
        int n = sc.nextInt();   
        int arr[] = new int[n+1];
        Arrays.fill(arr, -1);// for more accurate and generic answer
        // int result = clmb(n, arr);
         int result2 = clmbTab(n); 
        System.out.println("The number of ways to climb the stairs is: " + result2);
        sc.close();
    }
}
