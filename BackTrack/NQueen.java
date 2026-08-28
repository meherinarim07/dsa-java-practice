package BackTrack;
import java.util.Scanner;
public class NQueen {
    static int count=0;
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter size:");
        n=sc.nextInt();
        char[][]board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        nqueen(board,0);
        System.out.println("Total Solutions: " + count);
    }

    private static void nqueen(char[][] board, int row) {
        int n=board.length;
        if(row==n){//base case
            count++;
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    System.out.print(board[i][j]);
                }
                System.out.println();
            }
            System.out.println();
            return;
        }
        for(int j=0;j<n;j++) {//work and call
            if (issafe(board,row, j)) {
                board[row][j] = 'Q';
                nqueen(board,row+1);
                board[row][j]='.';//Backtrack
            }
        }
    }

    private static boolean issafe(char[][] board, int row, int col) {
        int n = board.length;

        // check column (above only)
        int i = row - 1;
        while (i >= 0) {
            if (board[i][col] == 'Q') return false;
            i--;
        }

        // check upper left diagonal
        i = row - 1;
        int j = col - 1;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') return false;
            i--;
            j--;
        }

        // check upper right diagonal
        i = row - 1;
        j = col + 1;
        while (i >= 0 && j < n) {
            if (board[i][j] == 'Q') return false;
            i--;
            j++;
        }

        return true;
    }

}

//RAGHAV PART

//    private static boolean issafe(char[][] board, int row, int col) {
//        int n=board.length;
//        //Check row->east and west
//        for(int j=0;j<n;j++){
//            if(board[row][j]=='Q')return false;
//        }
//        //Check column->north and south
//        for(int i=0;i<n;i++){
//            if(board[i][col]=='Q')return false;
//        }
//        //check north east
//        int i=row,j=col;
//        while(i>=0&&j<n){
//            if(board[i][j]=='Q')return false;
//            i--;j++;
//        }
//        //check south east
//        i=row;
//        j=col;
//        while(i<n&&j<n){
//            if(board[i][j]=='Q')return false;
//            i++;j++;
//        }
//        //check south west
//        i=row;
//        j=col;
//        while(i<n&&j>=0){
//            if(board[i][j]=='Q')return false;
//            i++;j--;
//        }
//        //check north west
//        i=row;4
//        j=col;
//        while(i>=0&&j>=0){
//            if(board[i][j]=='Q')return false;
//            i--;j--;
//        }
//        return true;
//    }
