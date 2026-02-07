 import java.util.*;

public class EditDist{
    public static int lcs(String str1, String str2){
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];
        
       
    
        
       
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                  dp[i][j]=dp[i-1][j-1];
                }
                else{
                 int add =dp[i][j-1] +1;    // add character
                 int delete = dp[i-1][j] +1; // delete character
                 int replace = dp[i-1][j-1] +1; // replace character 
            
                 dp[i][j] = Math.min(add, Math.min(delete, replace) );
               }
            
            }
            
    }
    return dp[n][m];
    }

    
    
        
        
    
    
public static void main(String args[]){
    String str1 ="intention";
    String str2 = "execution";
   
    System.out.println(lcs(str1, str2));
     
    
}
}
