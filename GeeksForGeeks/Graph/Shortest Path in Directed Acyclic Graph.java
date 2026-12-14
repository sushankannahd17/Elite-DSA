class Solution {
    public ArrayList<Integer> shortestPath(int V, int[][] edges) {
        // Code here
        final int INF=Integer.MAX_VALUE;
        List<List<int[]>> graph=new ArrayList<>();
        
        for (int i=0; i<V; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] edge : edges) {
            int src=edge[0], dest=edge[1], wgt=edge[2];
            graph.get(src).add(new int[] {dest, wgt});
        }
        
        int[] dist=new int[V];
        Arrays.fill(dist, INF);
        PriorityQueue<int[]> pqueue=new PriorityQueue<>((a, b)->Integer.compare(a[1], b[1]));
        
        dist[0]=0;
        pqueue.offer(new int[] {0, 0});
        
        while (!pqueue.isEmpty()) {
            int[] pop=pqueue.poll();
            
            int src=pop[0], wgt=pop[1];
            if (dist[src]<wgt) {
                continue;
            }
            
            for (int[] node : graph.get(src)) {
                int dest=node[0], tempWgt=node[1];
                
                int newWgt=tempWgt+wgt;
                if (newWgt<dist[dest]) {
                    pqueue.offer(new int[] {dest, newWgt});
                    dist[dest]=newWgt;
                }
            }
        }
        
        ArrayList<Integer> res=new ArrayList<>();
        for (int val : dist) {
            res.add(val==INF?-1:val);
        }
        
        return res;
    }
}