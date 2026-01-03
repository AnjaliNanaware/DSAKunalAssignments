public class WordSearch {

    public static boolean solve(char[][] board, String word,int i,int j,int index){

        if(index==word.length()) return true;

        if(i>=board.length || i < 0  ) return false;
        if(j>=board[0].length || j <0 ) return false;
        if(word.charAt(index)!=board[i][j]) return false;

       

        boolean ans=false;

        char c=board[i][j];


        //i forgot to consider right and up direction 
        
            board[i][j]='#';
            // System.out.println(word.substring(1));

             ans= solve(board,word,i,j+1,index+1) ||
                  solve(board,word,i,j-1,index+1) ||
                  solve(board,word,i-1,j,index+1) ||
                  solve(board,word,i+1,j,index+1);
                  
        

        board[i][j]=c;
        // }else{
        //     return false;
        // }

        return ans;
    }


    public boolean exist(char[][] board, String word) {
        //This will not work because here we are only assuming that out word will start from 0,0 position we didn't consider that the word can start at any index of matrix
        // return solve(board,word,0,0,0); 


        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                
                if(solve(board,word,i,j,0)) return true;
            }
        }

        return false;
    }
}