class TrieNode
{
    Map<Character, TrieNode> children;
    boolean isEndOfWord;

    public TrieNode()
    {
        children = new HashMap<>();
        isEndOfWord = false;
    }
}
class WordDictionary {
    /*
    Pattern identification - Tries + Recursion, but in search I couldnt convert it to code - how to loop over all children, just get the children's keyset, then do the recursive call
    */

    TrieNode root;

    public WordDictionary() {
        
        root = new TrieNode();

    }

    public void addWord(String word) {

        TrieNode node = root;

        for(Character ch : word.toCharArray())
        {
            if(!node.children.containsKey(ch))
            {
                node.children.put(ch, new TrieNode());
            }

            node = node.children.get(ch);
        }

        node.isEndOfWord = true;

    }

    public boolean search(String word) {

         return helper(root, word, 0);

    }

    private boolean helper(TrieNode node, String word, int index)
    {
        TrieNode curr = node;
 
        for(int i = index; i < word.length() ; i ++)
        {
            char ch = word.charAt(i);
           if(ch != '.')
           {
            if(!curr.children.containsKey(ch))
                return false;
            curr = curr.children.get(ch);
           }
           else
           {
            for(TrieNode child : curr.children.values())
            {
                if(helper(child, word, i + 1))
                    return true;
            }
            return false;
           }

            
        }

        return curr.isEndOfWord;
    }

}
