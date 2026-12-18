class Solution {
    public int findDelayTime(ArrayList<ArrayList<ArrayList<Integer>>> adj, int sr) {
        // code here
        int V=adj.size();
        final int INF=Integer.MAX_VALUE;
        
        List<List<int[]>> graph=new ArrayList<>();
        for (int node=0; node<V; node++) {
            graph.add(new ArrayList<>());
        }
        
        for (int src=0; src<V; src++) {
            for (ArrayList<Integer> a : adj.get(src)) {
                int dest=a.get(0), wgt=a.get(1);
                
                graph.get(src).add(new int[] {dest, wgt});
            }
        }
        
        
        int[] dist=new int[V];
        Arrays.fill(dist, INF);
        PriorityQueue<int[]> queue=new PriorityQueue<>((a, b)->Integer.compare(a[1], b[1]));
        
        queue.offer(new int[] {sr, 0});
        dist[sr]=0;
        
        while (!queue.isEmpty()) {
            int[] popped=queue.poll();
            
            int src=popped[0], wgt=popped[1];
            
            if (dist[src]<wgt) {
                continue;
            }
            
            for (int[] node : graph.get(src)) {
                int dest=node[0], tempWgt=node[1];
                
                int newWgt=tempWgt+wgt;
                if (newWgt<dist[dest]) {
                    queue.offer(new int[] {dest, newWgt});
                    dist[dest]=newWgt;
                }
            }
        }
        int maxDist=0;
        
        for (int i=0; i<V; i++) {
            if (dist[i]==INF) {
                return -1;
            }
            maxDist=Math.max(maxDist, dist[i]);
        }
        
        return maxDist;
    }
}