class TrieNode
{
    Map<Character, TrieNode> children;
    boolean isEndOfWord;
    int index;

    public TrieNode()
    {
        children = new HashMap<>();
        isEndOfWord = false;
        index = -1;
    }
}
class Solution {

    int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};

    int rows, cols;

    List<String> result;

    public List<String> findWords(char[][] board, String[] words) {

        //Intuition - Optimal Solution - Create a Trie, add all words to it and traverse through the board - due a dfs on a character to form a board and check if it is present in the Trie

        TrieNode root = new TrieNode();
        insert(root, words);

        rows = board.length;
        cols = board[0].length;

        result = new ArrayList<>();

        for(int i = 0; i < rows ; i++)
        {
            for(int j = 0 ; j < cols ; j++)
            {
                if(root.children.containsKey(board[i][j]))
                {
                    dfs(board,i,j,root, words);
                }
            }
        }

        return result;
        
    }

    private void dfs(char[][] board, int r, int c, TrieNode node, String[] words)
    {
        char ch = board[r][c];
        TrieNode curr = node.children.get(ch);

        if(curr == null)
            return ;
            
        if(curr.isEndOfWord)
        {
            int ind = curr.index;
            result.add(words[ind]);
            curr.isEndOfWord = false;
        }

        board[r][c] ='#';

        for(int[] dir : dirs)
        {
            int newX = dir[0] + r;
            int newY = dir[1] + c;

            if(newX >= 0 && newX < rows && newY >= 0 && newY < cols && curr.children.containsKey(board[newX][newY]))
            {
                dfs(board, newX, newY, curr, words);
            }
        }

        board[r][c] = ch;

        if(curr.children.isEmpty() && !curr.isEndOfWord)
        {
            node.children.remove(ch);
        }
    }

    private void insert(TrieNode root, String[] words)
    {
        for(int i = 0 ; i < words.length ; i++)
        {
            String word = words[i];
            TrieNode node = root;
            for(char ch : word.toCharArray())
            {
                if(!node.children.containsKey(ch))
                {
                    node.children.put(ch, new TrieNode());
                }

                node = node.children.get(ch);
            }

            node.isEndOfWord = true;
            node.index = i;
        }
    }
}
