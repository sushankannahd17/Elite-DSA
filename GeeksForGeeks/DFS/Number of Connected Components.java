class Solution {
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        // code here
        List<List<Integer>> graph=new ArrayList<>();
        
        for (int i=0; i<V; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (ArrayList<Integer> edge : edges) {
            int src=edge.get(0), dest=edge.get(1);
            
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }
        
        int ctr=0;
        boolean[] visited=new boolean[V];
        for (int i=0; i<V; i++) {
            if (!visited[i]) {
                dfs(i, visited, graph);
                ctr++;
            }
        }
        
        return ctr;
    }
    
    private void dfs(int src, boolean[] visited, List<List<Integer>> graph) {
        visited[src]=true;
        
        for (int node : graph.get(src)) {
            if (!visited[node]) {
                dfs(node, visited, graph);    
            }
        }
    }
}