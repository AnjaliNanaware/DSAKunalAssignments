//with DP -Memoization  R5
public class LongestCommonSubsequence {

    public static int solve(String s1,String s2,int i,int j,int[][] dp){

        if(s1.length()==i) return 0;

        if(s2.length()==j) return 0;

        if(dp[i][j]!=-1) return dp[i][j];

        int ans=0;

        if(s1.charAt(i)==s2.charAt(j)){
            dp[i][j]=1 + solve(s1,s2,i+1,j+1,dp);
            
        }else{
            dp[i][j]=Math.max(solve(s1,s2,i,j+1,dp),solve(s1,s2,i+1,j,dp));
        }

        return dp[i][j];
    }

    public int longestCommonSubsequence(String text1, String text2) {
        
        int[][] dp=new int[text1.length()][text2.length()];

        for(int i=0;i<text1.length();i++){
            for(int j=0;j<text2.length();j++){
                dp[i][j]=-1;
            }
        }

        return solve(text1,text2,0,0,dp);

    }
}