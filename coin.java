import java.util.*; 
public class coin {
    public static int coinChange(int coins[], int sum) {
        int n = coins.length;
        int dp[][] = new int[n+1][sum+1];
        for(int i=0; i<=n; i++){
            dp[i][0] = 1; // sum=0 can be formed by 0 coins
        }   


        for(int i=1; i<n+1; i++){
            for(int j=1; j<sum+1; j++){
                if(coins[i-1] <= j){
                    int take = dp[i][j - coins[i-1]]; // ✅ unbounded
                    int notTake = dp[i-1][j];
                    dp[i][j] = take + notTake;
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
          return dp[n][sum];
    }        
public static void main(String args[]) {
        int coins[] = {1, 2, 3};
        int amount = 4;
        System.out.println("Minimum coins required: " + coinChange(coins, amount));
    }
    
}
