class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {

        //Intuition - Hierholzer's algorithm - modified DFS approach - Hierholzer's algorithm finds an Eulerian path or circuit, meaning a walk that uses every edge of a graph exactly once, in linear time. - ticket here is from src to dest

        Map<String, PriorityQueue<String>> graph = new HashMap<>();

        for(List<String> ticket : tickets)
            graph.put(ticket.get(0), new PriorityQueue<>());

        for(List<String> ticket : tickets)
        {
            PriorityQueue<String> queue = graph.get(ticket.get(0));
            queue.offer(ticket.get(1));
            graph.put(ticket.get(0), queue);
        }

        List<String> result = new ArrayList<>();

        dfs(result, graph, "JFK");

        Collections.reverse(result);

        return result;
        
    }

    private void dfs(List<String> result, Map<String, PriorityQueue<String>> graph, String source)
    {
        PriorityQueue<String> queue = graph.get(source);

        while(queue!= null && !queue.isEmpty())
        {
            String dest = queue.poll();

            dfs(result, graph,dest);
        }

        result.add(source);
    }
}
