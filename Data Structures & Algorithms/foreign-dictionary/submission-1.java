class Solution {
    public String foreignDictionary(String[] words) {
        //Intuition - Topological sort as a character should come before another character

        Map<Character, Set<Character>> graph = new HashMap();
        StringBuilder result = new StringBuilder();
        Queue<Character> queue = new LinkedList<>();
        Map<Character, Integer> indegree = new HashMap<>();

        //Build graph

        for(String word : words)
        {
            for(Character ch : word.toCharArray())
            {
                graph.put(ch, new HashSet<>());
                indegree.put(ch,0);
            }
        }

        for(int i = 0 ; i < words.length -1; i++)
        {
            String w1 = words[i];
            String w2 = words[i+1];
            int minLen = Math.min(w1.length(), w2.length());

            if(w1.length() > w2.length() && w1.substring(0,minLen).equals(w2.substring(0,minLen)))
            return "";

            for(int j = 0 ; j < minLen ; j++)
            {
                if(w1.charAt(j) != w2.charAt(j))
                {
                    if(!graph.get(w1.charAt(j)).contains(w2.charAt(j)))
                    {
                        graph.get(w1.charAt(j)).add(w2.charAt(j));
                        indegree.put(w2.charAt(j), indegree.get(w2.charAt(j))+1);
                    }
                    break;
                }
            }
        }

        for(char ch : indegree.keySet())
        {
            if(indegree.get(ch) == 0)
            {
                queue.offer(ch);
            }
        }

        while(!queue.isEmpty())
        {
            char ch = queue.poll();

            result.append(ch);

            for(char nei : graph.get(ch))
            {
                indegree.put(nei, indegree.get(nei)-1);
                if(indegree.get(nei) == 0)
                    queue.offer(nei);
            }
        }

        if(result.length() != indegree.size())
            return "";
        
        return result.toString();

      
    }
}
