import java.util.* ;
import java.io.*; 
public class Solution 
{
    static ArrayList<ArrayList<Integer>> result;
    public static ArrayList<ArrayList<Integer>> nQueens(int N)
    {
        // Write Your Code Here
        result = new ArrayList<>();
        char[][] board=new char[N][N];
        boolean[] rowFlag=new boolean[N], colFlag=new boolean[N], d1Flag=new boolean[N+N-1], d2Flag=new boolean[N+N-1];

        solve(board, rowFlag, colFlag, d1Flag, d2Flag, N, 0, 0);
        for (int idx=0; idx<N; idx++) {
            Arrays.fill(board[idx], '.');
        }
        return result;
    } 

    private static void solve(char[][] board, boolean[] rowFlag, boolean[] colFlag, boolean[] d1Flag, boolean[] d2Flag, int N, int row, int col) {
        if (row==N) {
            result.add(new ArrayList<>());
            for (int sRow=0; sRow<N; sRow++) {
                for (int sCol=0; sCol<N; sCol++) {
                    result.get(result.size()-1).add(board[sRow][sCol]=='Q'?1:0);
                }
            }
            return;
        }

        if (col==N) {
            return;
        }

        if (!rowFlag[row] && !colFlag[col] && !d1Flag[row+col] && !d2Flag[N-1-row+col]) {
            rowFlag[row] = colFlag[col] = d1Flag[row+col] = d2Flag[N-1-row+col] = true;
            board[row][col]='Q';

            solve(board, rowFlag, colFlag, d1Flag, d2Flag, N, row+1, 0);
            rowFlag[row] = colFlag[col] = d1Flag[row+col] = d2Flag[N-1-row+col] = false;
            board[row][col]='.';
        }

        solve(board, rowFlag, colFlag, d1Flag, d2Flag, N, row, col+1);
    }
} 
