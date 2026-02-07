public class StrConver {

    public static int lcsTab(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();

        int[][] dp = new int[n + 1][m + 1];

        // tabulation
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    int insertion= dp[i][j - 1] + 1;
                    int deletion= dp[i - 1][j] + 1;
                    dp[i][j] = Math.min(insertion, deletion);
                }
            }
        }

        return dp[n][m];
    }

    public static void main(String[] args) {
        String str1 = "pear";
        String str2 = "sea";

        int lcs = lcsTab(str1, str2);

        int deletions = str1.length() - lcs;
        int insertions = str2.length() - lcs;

        System.out.println("Deletions = " + deletions);
        System.out.println("Insertions = " + insertions);
    }
    
}
