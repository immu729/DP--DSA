// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
public class knapTab {
  
public static void print2DArray(int arr[][]){
    for(int i=0; i<arr.length; i++){
        for(int j=0; j<arr[0].length; j++){
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
    }
    System.out.println();
}   

public static int knapsack(int wt[], int val[], int W) {
    
    int n = wt.length;
    int dp[][] = new int[n+1][W+1];


    for(int i=1; i<=n; i++){
        for(int j=1; j<=W; j++){

            if(wt[i-1] <= j){
                int ans1 = val[i-1] + dp[i-1][j - wt[i-1]];
                int ans2 = dp[i-1][j]; 

                dp[i][j] = Math.max(ans1, ans2);
                
            } else {
                dp[i][j] = dp[i-1][j];
            }
        }
    }
    print2DArray(dp);
    return dp[n][W];
}

    public static void main(String[] args) {
      int val[]={15,14,10,45,30};
      int wt[]={2,5,1,3,4};
      int W = 7;
      
      
        // print2DArray(dp);
        System.out.println(knapsack(wt, val, W));
        
    
    }
}