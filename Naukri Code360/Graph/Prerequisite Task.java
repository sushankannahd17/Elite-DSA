import java.util.* ;
import java.io.*; 
public class Solution {
    public static boolean prerequisiteTask(int[][] dependency, int V, int E) {
        // Write your code here.
        List<List<Integer>> graph=new ArrayList<>();

        for (int i=0; i<=V; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : dependency) {
            int src=edge[1], dest=edge[0];

            graph.get(src).add(dest);
        }

        int[] inDeg=new int[V+1];
        for (int i=0; i<=V; i++) {
            for (int node : graph.get(i)) {
                inDeg[node]++;
            }
        }

        Queue<Integer> queue=new LinkedList<>();
        for (int i=0; i<=V; i++) {
            if (inDeg[i]==0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int src=queue.poll();

            for (int node:graph.get(src)) {
                inDeg[node]--;

                if (inDeg[node]==0) {
                    queue.offer(node);
                }
            }
        }

        for (int i=0; i<=V; i++) {
            if (inDeg[i]!=0) {
                return false;
            }
        }

        return true;
    }
}