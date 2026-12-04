class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        //Intuition - Bellman Fords Algorithm  - cheapest price using atmost k stops - strech during every stop

        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        for(int i = 0 ; i <= k ; i++)
        {
            int[] temp = Arrays.copyOf(prices, n);
            for(int[] flight : flights)
            {
                int u = flight[0];
                int v = flight[1];
                int price = flight[2];

                if(prices[u] != Integer.MAX_VALUE && price + prices[u] < temp[v])
                {
                    temp[v] = prices[u] + price;
                }
            }
            prices = temp;
        }

        return prices[dst] != Integer.MAX_VALUE ? prices[dst] : -1;

    }
}