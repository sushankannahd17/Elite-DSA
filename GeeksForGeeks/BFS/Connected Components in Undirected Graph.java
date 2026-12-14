class Solution {
    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
        // code here
        ArrayList<ArrayList<Integer>> result=new ArrayList<>(), graph=new ArrayList<>();
        
        for (int i=0; i<V; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] edge : edges) {
            int src=edge[0], dest=edge[1];
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }
        
        boolean[] visited=new boolean[V];
        for (int i=0; i<V; i++) {
            if (!visited[i]) {
                result.add(bfs(graph, i, visited));
            }
        }
        
        return result;
    }
    
    private ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> graph, int startNode, boolean[] visited) {
        Queue<Integer> queue=new LinkedList<>();
        
        queue.offer(startNode);
        visited[startNode]=true;
        ArrayList<Integer> res=new ArrayList<>();
        
        while (!queue.isEmpty()) {
            int src=queue.poll();
            res.add(src);
            for (int node : graph.get(src)) {
                if (!visited[node]) {
                    queue.offer(node);
                    visited[node]=true;
                }
            }
        }
        
        return res;
    }
}