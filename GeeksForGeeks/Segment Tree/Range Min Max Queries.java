class Solution {
    public ArrayList<ArrayList<Integer>> rangeMinMaxQueries(int[] arr,
                                                            int[][] queries) {
        // code here
        int N=arr.length;
        int newN=1;
        while (newN<N) {
            newN<<=1;
        }

        int[] maxTree=new int[newN+newN], minTree=new int[newN+newN];
        Arrays.fill(maxTree, Integer.MIN_VALUE);
        Arrays.fill(minTree, Integer.MAX_VALUE);

        for (int idx=0; idx<N; idx++) {
            maxTree[newN+idx]=arr[idx];
            minTree[newN+idx]=arr[idx];
        }

        for (int idx=newN-1; idx>0; idx--) {
            maxTree[idx]=Math.max(maxTree[idx*2], maxTree[idx*2+1]);
            minTree[idx]=Math.min(minTree[idx*2], minTree[idx*2+1]);
        }
        N=newN;

        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        for (int[] query : queries) {
            int q=query[0];

            if (q==1) {
                int lt=query[1], rt=query[2];
                result.add(new ArrayList<>(List.of(findMin(minTree, N, 1, 1, N, lt+1, rt+1), findMax(maxTree, N, 1, 1, N, lt+1, rt+1))));
            }else if (q==2) {
                int idx=query[1], val=query[2];
                updateMin(minTree, N, 1, 1, N, idx+1, val);
                updateMax(maxTree, N, 1, 1, N, idx+1, val);
            }
        }

        return result;   
    }

    private int findMin(int[] arr, int N, int node, int lt, int rt, int qlt, int qrt) {
        if (lt>qrt || qlt>rt) {
            return Integer.MAX_VALUE;
        }

        if (qlt<=lt && rt<=qrt) {
        	return arr[node];
        }
        int mid=lt+(rt-lt)/2;
        return Math.min(findMin(arr, N, node*2, lt, mid, qlt, qrt), findMin(arr, N, node*2+1, mid+1, rt, qlt, qrt));
    }

    private int findMax(int[] arr, int N, int node, int lt, int rt, int qlt, int qrt) {
        if (lt>qrt || qlt>rt) {
            return Integer.MIN_VALUE;
        }

        if (qlt<=lt && rt<=qrt) {
        	return arr[node];
        }
        int mid=lt+(rt-lt)/2;
        return Math.max(findMax(arr, N, node*2, lt, mid, qlt, qrt), findMax(arr, N, node*2+1, mid+1, rt, qlt, qrt));
    }

    private void updateMax(int[] arr, int N, int node, int lt, int rt, int pos, int val) {
    	if (lt>pos || rt<pos) {
    		return;
    	}

    	if (pos<=lt && rt<=pos) {
    		arr[node]=val;
    		return;
    	}
    	int mid=lt+(rt-lt)/2;
    	updateMax(arr, N, node*2, lt, mid, pos, val);
    	updateMax(arr, N, node*2+1, mid+1, rt, pos, val);

    	arr[node]=Math.max(arr[node*2], arr[node*2+1]);
    }

    private void updateMin(int[] arr, int N, int node, int lt, int rt, int pos, int val) {
    	if (lt>pos || pos>rt) {
    		return;
    	}

    	if (pos<=lt && rt<=pos) {
    		arr[node]=val;
    		return;
    	}
    	int mid=lt+(rt-lt)/2;
    	updateMin(arr, N, node*2,  lt, mid, pos, val);
    	updateMin(arr, N, node*2+1, mid+1, rt, pos, val);

    	arr[node]=Math.min(arr[node*2], arr[node*2+1]);
    }
}