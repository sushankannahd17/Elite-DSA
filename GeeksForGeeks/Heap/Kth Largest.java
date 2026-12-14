class Solution {
    public static int kthLargest(int arr[], int k) {
        // code here
        PriorityQueue<Integer> pqueue=new PriorityQueue<>(Collections.reverseOrder());
        
        for (int val : arr) {
            pqueue.offer(val);
        }
        
        while (k-->1) {
            pqueue.poll();
        }
        
        return pqueue.poll();
    }
}