class SkipAs{

    public static void solve(String str,StringBuilder ans,int idx){

        if(idx==str.length()){
            return;
        }

        if(str.charAt(idx)!='a') ans.append(str.charAt(idx));

        solve(str,ans,idx+1);

    }

    //without taking ans as parameter 
    public static String solve(String str,int idx){

        if(idx==str.length()){
            return "";
        }

        if(str.charAt(idx)!='a') {
            return str.charAt(idx) + solve(str,idx+1);
        }
        
        return solve(str,idx+1);
    }

    public static String skipWord(String str,String word){

        if(str.length()==0) return "";


        if(str.startsWith(word)){
            return skipWord(str.substring(word.length()),word);
        }
        
        return str.charAt(0)+skipWord(str.substring(1),word);
        
    }

    public static void main(String[] args) {
        
        String str="baccab";
        StringBuilder ans =new StringBuilder();

        solve(str,ans,0);

        System.out.println(ans);

        System.out.println(solve(str,0));

        System.out.println(skipWord("bapplebcd","apple"));

    }
}

