class Solution {

    //Intuition - DFS - on the border - make it 'T' and later loop make other X and the 'T' ones as 'O'
    int rows, cols;
    int[][] dirs = {{0,1},{1,0},{-1,0},{0,-1}};
    int[][] visit;

    public void solve(char[][] board) {

        rows = board.length;
        cols = board[0].length;

        for(int r = 0 ; r < rows ; r++)
        {
            if(board[r][0] == 'O')
                dfs(board,r,0);

            if(board[r][cols-1] == 'O')
                dfs(board,r,cols-1);
        }

        for(int c = 0 ; c < cols ; c++)
        {
            if(board[0][c] == 'O')
                dfs(board,0,c);
            if(board[rows-1][c] == 'O')
                dfs(board,rows-1,c);
        }

        for(int i = 0 ; i < rows ; i++)
        {
            for(int j = 0 ; j < cols ; j++)
            {
                if(board[i][j] == 'O')
                    board[i][j] = 'X';
                else if(board[i][j] == 'T')
                    board[i][j] = 'O';
            }

        }
     
    }

    public void dfs(char[][] board, int row, int col)
    {
        
        board[row][col] = 'T';

        for(int[] dir : dirs)
        {
            int newRow = dir[0] + row;
            int newCol = dir[1] + col;

            if(newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && board[newRow][newCol] == 'O')
            {
                dfs(board, newRow, newCol);
            }   
        }
    
    }
}
