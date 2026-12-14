import java.util.* ;
import java.io.*; 

public class Solution {

    // minHeap function which take size of Queries and Queries as Input.
// Returns an array out outputs depending on the query.
    static int[] minHeap(int n, int[][] q) {
        // Write your code here.
        List<Integer> res=new ArrayList<>();
        PriorityQueue<Integer> pqueue=new PriorityQueue<>();
        for (int[] query : q) {
            if (query[0]==0) {
                pqueue.offer(query[1]);
            }else {
                res.add(pqueue.poll());
            }
        }

        int[] re=new int[res.size()];
        for (int idx=0; idx<res.size(); idx++) {
            re[idx]=res.get(idx);
        }

        return re;
    }
}