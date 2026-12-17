class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
        if (V-1!=edges.length) {
            return false;
        }
        boolean[] visited=new boolean[V];
        
        List<List<Integer>> graph=new ArrayList<>();
        for (int i=0; i<V; i++) graph.add(new ArrayList<>());
        
        for (int[] edge : edges) {
            int src=edge[0], dest=edge[1];
            
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }
        
        Queue<Integer> queue=new LinkedList<>();
        queue.offer(0);
        visited[0]=true;
        int ctr=1;
        
        while (!queue.isEmpty()) {
            int src=queue.poll();
            
            for (int node : graph.get(src)) {
                if (!visited[node]) {
                    queue.offer(node);
                    visited[node]=true;
                    ctr++;
                }
                
            }
        }
        
        return ctr==V;
    }
}