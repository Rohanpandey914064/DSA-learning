public class sudoku {
    //check is safe or not
    public static boolean IsSafe(int sudoku[][], int row , int col, int digit){
        //column check
        for(int i=0;i<9;i++){
            if(sudoku[i][col] == digit) {
                return false;
            }
        }
        //row check
        for(int j=0;j<9;j++){
            if(sudoku[row][j] == digit) {
                return false;
            }
        }
        //grid check
        int sr = (row/3)*3;// new concept kisi grid ke specific index ke start me jana ho to 
        int sc = (col/3)*3;
        for(int i = sr; i<sr+3; i++){
            for(int j = sc; j<sc+3;j++){
                if(sudoku[i][j] == digit){
                    return false;
                }
            }
        }
        return true;
    }
    //function for solving sudoku
    public static boolean IsSudoku(int sudoku[][], int row, int col ){
        // base case
        if(row == 9){
            return true;
        }
        //recursion work
        int NewRow = row;
        int NewCol = col + 1;
        if(col+1 == 9){
            NewRow = row + 1;
            NewCol = 0;
        }
        if(sudoku[row][col] != 0){
            return IsSudoku(sudoku, NewRow, NewCol);
        }
        for(int digit = 1; digit<=9; digit++){
            if(IsSafe(sudoku , row, col, digit)){
                sudoku[row][col] = digit;
                if(IsSudoku(sudoku, NewRow, NewCol)){
                    return true;
                }
                sudoku[row][col] = 0;//backtracking work
            }
        }
        return false;
    } 
    //print element
    public static void print(int board[][]) {
        for(int i=0;i<board.length;i++) {
            for(int j=0;j<board.length;j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int sudoku[][] = {{0,0,8,0,0,0,0,0,0},
    {4,9,0,1,5,7,0,0,2},
    {0,0,3,0,0,4,1,9,0},
    {1,8,5,0,6,0,0,2,0},
    {0,0,0,0,2,0,0,6,0},
    {9,6,0,4,0,5,3,0,0},
    {0,3,0,0,7,2,0,0,4},
    {0,4,9,0,3,0,0,5,7},
    {8,2,7,0,0,9,0,1,3}};
        if(IsSudoku(sudoku, 0, 0)){
            System.out.println("sudoku exist");
            print(sudoku);
        }else{
            System.out.println("sudoku does not exist");
        }
    }
}
