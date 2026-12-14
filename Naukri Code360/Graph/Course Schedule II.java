import java.util.*;
public class Solution {
    public static List<Integer> findSchedule(int V, List<List<Integer>> edges) {
        // Write your code here.
        List<List<Integer>> graph=new ArrayList<>();

        for (int i=0; i<=V; i++) {
            graph.add(new ArrayList<>());
        }
        for (List<Integer> edge : edges) {
            int src=edge.get(1), dest=edge.get(0);

            graph.get(src).add(dest);
        }

        int[] inDeg=new int[V+1];
        for (int i=0; i<=V; i++) {
            for (int node : graph.get(i)) {
                inDeg[node]++;
            }
        }

        Queue<Integer> queue=new LinkedList<>();
        boolean[] visited=new boolean[V+1];

        for (int idx=0; idx<=V; idx++) {
            if (inDeg[idx]==0) {
                queue.offer(idx);
                visited[idx]=true;
            }
        }

        List<Integer> res=new ArrayList<>();
        while (!queue.isEmpty()) {
            int src=queue.poll();
            res.add(src);
            for (int node : graph.get(src)) {
                inDeg[node]--;
                if (inDeg[node]==0) {
                    queue.offer(node);
                    visited[node]=true;
                }
            }
        }

        for (int idx=0; idx<=V; idx++) {
            if (inDeg[idx]!=0) {
                return new ArrayList<>();
            }
        }

        return res;
    }
}