public class lcSubTab {
    public static int lcs(String str1, String str2){
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];

        int ans =0;
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                  dp[i][j]=dp[i-1][j-1]+1;
                  ans = Math.max(ans, dp[i][j]);
                }
                else{

                 dp[i][j]=0;;
            
                }
            
            }
        }   
     return ans;
    }
    
    
public static void main(String args[]){
    String str1 ="abcdef";
    String str2 = "abdef";
    
   int dp[][] = new int[str1.length()+1][str2.length()+1];
    for(int i=0; i<str1.length()+1; i++){
        for(int j=0; j<str2.length()+1; j++){
            dp[i][j] = 0;
        }
    }
    
    System.out.println(lcs(str1, str2));
     
    
}
}
