class MedianFinder {

    //Intuition - 

    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;

    public MedianFinder() {

        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
        
    }
    
    public void addNum(int num) {

      maxHeap.offer(num);
      minHeap.offer(maxHeap.poll());

        //Balance

       if(minHeap.size() > maxHeap.size())
            maxHeap.offer(minHeap.poll());
        
    }
    
    public double findMedian() {

        int even = (minHeap.size() + maxHeap.size())%2;

        if(even == 0)
        {
            return (double)(minHeap.peek() + maxHeap.peek())/2;
        }
        else
        {
            return maxHeap.peek();
        }
        
    }
}
