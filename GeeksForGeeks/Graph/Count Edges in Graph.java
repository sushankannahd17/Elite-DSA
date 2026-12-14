class Solution {
    public int countEdges(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int len=0;
        
        for (ArrayList<Integer> node:adj) {
            len+=node.size();
        }
        
        return len/2;
    }
}