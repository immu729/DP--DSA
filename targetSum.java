
public class targetSum {

    

public static boolean tsum(int num[], int sum) {
    int n = num.length;
    boolean dp[][] = new boolean[n+1][sum+1];

    // initialization
    for(int i=0; i<=n; i++){
        dp[i][0] = true; // sum=0 can be formed by empty subset
    }

    for(int i=1; i<=n; i++){
        for(int j=1; j<=sum; j++){

            if(num[i-1] <= j && dp[i-1][j-num[i-1]]==true){
            
                dp[i][j] = true;

            } else if(dp[i-1][j]==true){
                dp[i][j] = true;
            }
        }
    }
    // print2DArray(dp);
    return dp[n][sum];
}

    public static void main(String[] args) {
      int num[]={4,2,7,1,3};
      int W = 10;
      
      
        // print2DArray(dp);
        System.out.println(tsum(num,W));
        
    
    }
}
     