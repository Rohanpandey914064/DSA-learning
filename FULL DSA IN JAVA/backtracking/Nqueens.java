public class Nqueens {
    //is safe for hours
    public static boolean IsSafeHourse(char board[][], int row , int col){
        //top left
       if(row-2>=0 && col-1>=0 && board[row-2][col-1]=='H'){
        return false;
       }
       //top right 
       if(row-2>=0 && col+1<board.length && board[row-2][col+1]=='H'){
        return false;
       }
       //vartical left 
       if(row-1 >=0 && col-2 >=0 && board[row-1][col-2]=='H' ){
        return false;
       }
       //vartical right
       if(row-1>=0 && col+2<board.length && board[row-1][col+2]=='H'){
        return false;
       }/* 
       //low left
       if(row+2<board.length && col-1>=0 && board[row+2][col-1]=='H'){
        return false;
       }
       //top right 
       if(row+2<board.length && col+1<board.length && board[row+2][col+1]=='H'){
        return false;
       }
       //vartical left low
       if(row+1 <board.length && col-2 >=0 && board[row+1][col-2]=='H' ){
        return false;
       }
       //vartical right low
       if(row+1<board.length && col+2 < board.length && board[row+1][col+2]=='H'){
        return false;
       }*/
       return true; 
    }
    //function for N-Hourse chess board
    public static void nHourse(char board[][], int row){
        //base case
        if(row == board.length) {
            print(board);
            return;
        }
        //recursion work
        for(int j=0;j<board.length;j++){
            if(IsSafeHourse(board,row,j)){
                board[row][j] = 'H';
                nHourse(board, row+1);//recursion work
                board[row][j] = 'x';//backtracking work  
            }
        }
    }





    //is safe for Queen 
    public static boolean IsSafe(char board[][], int row , int col){
        //vertical up
        for(int i=row-1;i>=0;i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //diag left 
       for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        //diag right 
        for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
    //function for N-Queen chess board
   /*public static void nQueens(char board[][], int row){
        //base case
        if(row == board.length) {
            //print(board);
            count++;
            return;
        }
        //recursion work
        for(int j=0;j<board.length;j++){
            if(IsSafe(board,row,j)){
                board[row][j] = 'Q';
                nQueens(board, row+1);//recursion work
                board[row][j] = 'x';//backtracking work  
            }
        }
    }*/
    //check nQueen is posible and print only one solution
     public static boolean nQueens(char board[][], int row){
        //base case
        if(row == board.length) {
            return true;
        }
        //recursion work
        for(int j=0;j<board.length;j++){
            if(IsSafe(board,row,j)){
                board[row][j] = 'Q';
               if(nQueens(board, row+1)){
                return true;
               }//recursion work
                board[row][j] = 'x';//backtracking work  
            }
        }
        return false;
    }
    //print 
    public static void print(char board[][]) {
        System.out.println("-----chess mat khelo-------");
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board.length;j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
    static int count = 0;
    public static void main(String[] args) {
        int n = 4;
        char board[][] = new char[n][n];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                board[i][j] = 'x';
            }
        }
        if(nQueens(board, 0)){
            System.out.println("N Queen is possible ");
            print(board);
        }else {
            System.out.println("N Queen is not possible ");
        }
        //nQueens(board, 0);
        //System.out.println("number of way to print n Queen "+ count);
    }
}
