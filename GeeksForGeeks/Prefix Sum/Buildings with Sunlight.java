class Solution {
    public int visibleBuildings(int[] arr) {
        // code here
        int N=arr.length;
        
        int[] pMax=new int[N];
        pMax[0]=arr[0];
        
        for (int i=1; i<N; i++) {
            pMax[i]=Math.max(pMax[i-1], arr[i]);
        }
        
        int ctr=0;
        for (int idx=0; idx<N; idx++) {
            if (arr[idx]==pMax[idx]) {
                ctr++;
            }
        }
        
        return ctr;
    }
}