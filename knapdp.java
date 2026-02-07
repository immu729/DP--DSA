import java.util.*;
public class knapdp {

    public static int knapdp(int wt[], int val[], int W, int n, int dp[][]){
        if(n == 0 || W == 0){
            return 0;
        }

        if(dp[W][n] != -1){
            return dp[W][n];
        }

        if(wt[n - 1] <= W){

            int ans1 = val[n - 1] + knapdp(wt, val, W - wt[n - 1], n - 1 , dp);
            int ans2 = knapdp(wt, val, W, n - 1, dp);

            return dp[W][n] = Math.max(ans1, ans2);

        } else {
            return dp[W][n] = knapdp(wt, val, W, n - 1, dp);
        }
    }

    public static void main (String args[]){
        int val[] = {32, 35, 1, 50, 45};
        int wt[]  = {4,  5,  1,  3,  2};
        int W = 7; // knapsack capacity
        int n = val.length;

        int dp[][] = new int[W+1][n+1];
        
        for(int i=0; i<dp.length; i++){ // dp length is W+1 i mean row length
            for(int j=0; j<dp[0].length; j++){
                dp[i][j] = -1;
            }
        }


        int maxValue = knapdp(wt, val, W, n, dp);

        System.out.println("The maximum value in Knapsack is: " + maxValue);
    }
}
