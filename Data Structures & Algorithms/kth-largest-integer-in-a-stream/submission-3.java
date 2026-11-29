class KthLargest {

    //Intution - you create a min heap addition of elements is not needed

    int k;
    PriorityQueue<Integer> heap;

    public KthLargest(int k, int[] nums) {

        this.heap = new PriorityQueue<>();
        this.k = k;

        for(int num : nums)
        {
            this.heap.offer(num);

            if(this.heap.size() > k)
                this.heap.poll();
        }
        
    }
    
    public int add(int val) {

        this.heap.offer(val);

        if(this.heap.size() > k)
                this.heap.poll();

        return this.heap.peek();

        
    }
}
