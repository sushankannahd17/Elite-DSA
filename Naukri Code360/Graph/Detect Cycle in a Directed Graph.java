import java.util.*;
public class Solution {
  public static boolean detectCycleInDirectedGraph(int V, ArrayList<ArrayList<Integer>> edges) {
    // Write your code here.
    List<List<Integer>> graph=new ArrayList<>();

    for (int i=0; i<=V; i++) {
      graph.add(new ArrayList<>());
    }

    for (ArrayList<Integer> edge : edges) {
      int src=edge.get(0), dest=edge.get(1);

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

      for (int node : graph.get(src)) {
        inDeg[node]--;
        if (inDeg[node]==0) {
          queue.offer(node);
        }
      }
    }

    for (int i=0; i<=V; i++) {
      if (inDeg[i]!=0) {
        return true;
      }
    }

    return false;
  }
}