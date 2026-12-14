class Solution {
    public boolean prerequisiteTasks(int N, int[][] pre) {
        // code here
        List<List<Integer>> graph=new ArrayList<>();
        for (int i=0; i<N; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] edge : pre) {
            int src=edge[1], dest=edge[0];
            
            graph.get(src).add(dest);
        }
        
        int[] inDeg=new int[N];
        for (int i=0; i<N; i++) {
            for (int node : graph.get(i)) {
                inDeg[node]++;
            }
        }
        
        Queue<Integer> queue=new LinkedList<>();
        boolean[] visited=new boolean[N];
        for (int i=0; i<N; i++) {
            if (inDeg[i]==0) {
                queue.offer(i);
                visited[i]=true;
            }
        }
        
        while (!queue.isEmpty()) {
            int src=queue.poll();
            
            for (int node : graph.get(src)) {
                inDeg[node]--;
                if (inDeg[node]==0) {
                    queue.offer(node);
                    visited[node]=true;
                }
            }
        }
        
        for (int i=0; i<N; i++) {
            if (inDeg[i]!=0) {
                return false;
            }
        }
        
        return true;
    }
}