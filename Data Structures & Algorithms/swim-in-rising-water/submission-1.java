class Solution {
    public int swimInWater(int[][] grid) {

        //Intuition - Djikstras Algorithm - find minimum dist from source node to every other node in the graph, Dijkstra never unvisits a cell - as its the best path
        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> minHeap = new PriorityQueue<>(new Comparator<int[]>(){

            public int compare(int[] a, int[] b)
            {
                return a[2] - b[2];
            }
    });

        int[][] dist = new int[rows][cols];

        for(int[] row : dist)
        {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dist[0][0] = grid[0][0];

        minHeap.offer(new int[]{0,0, grid[0][0]});

        int[][] dirs = {{1,0},{0,1},{-1,0},{0,-1}};

        while(!minHeap.isEmpty())
        {
            int[] node = minHeap.poll();

            int r = node[0];
            int c = node[1];
            int d = node[2];

            if(dist[r][c] < d)
                continue;


            for(int[] dir : dirs)
            {
                int newX = r + dir[0];
                int newY = c + dir[1];

                if(newX >= 0 && newX < rows && newY >= 0 && newY < cols)
                {
                    int cand = Math.max(d, grid[newX][newY]);
                    if(cand < dist[newX][newY])
                    {
                    dist[newX][newY] = cand;
                    minHeap.offer(new int[]{newX, newY, dist[newX][newY]});
                    }
                }
            }


        }

        return dist[rows-1][cols-1];
        
    }
}
