class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        //Intuition - Djikstra's Algorithm - min Time from one to all the nodes in a graph

        Map<Integer, List<int[]>> graph = new HashMap<>();

        int[] d = new int[n+1];

        for(int i = 1 ; i <= n ; i++)
        {
            d[i] = Integer.MAX_VALUE;
        }


        for(int[] time : times)
        {
            int u = time[0], v = time[1], dist = time[2];

            List<int[]> pair = new ArrayList<>();

            if(graph.containsKey(u))
                pair = graph.get(u);
            
            pair.add(new int[]{v, dist});

            graph.put(u, pair);
        }

        Queue<int[]> minHeap = new PriorityQueue<>(new Comparator<int[]>()
        {
            public int compare(int[] a, int[] b)
            {
                return a[1] - b[1];
            }
        });

        minHeap.offer(new int[]{k, 0});

        d[k] = 0 ;


        while(!minHeap.isEmpty())
        {
            int[] node = minHeap.poll();

            if(d[node[0]] < node[1])
                continue;

            if(graph.containsKey(node[0]))
            {
                for(int[] nei : graph.get(node[0]))
                {
                    if(d[nei[0]] > d[node[0]] + nei[1])
                    {
                        d[nei[0]] = d[node[0]] + nei[1];
                    
                    minHeap.offer(new int[]{nei[0], nei[1] + d[node[0]]});
                    }
                }
            }
        }

        int mxTime = 0;

        for(int i = 1 ; i <= n ; i++)
        {
            if(d[i] == Integer.MAX_VALUE)
                return -1;

            mxTime = Math.max(mxTime, d[i]);
            
        }

        return mxTime;

        
    }
}