class Solution {
    public int kthSmallest(int[][] mat, int k) {
        // code here
        PriorityQueue<Integer> pqueue=new PriorityQueue<>();
        
        for (int[] row : mat) {
            for (int val : row) {
                pqueue.offer(val);
            }
        }
        
        while (k-->1) {
            pqueue.poll();
        }
        
        return pqueue.poll();
    }
}
