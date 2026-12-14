import java.util.* ;
import java.io.*; 


public class Solution {
	public static int[] pathQueries(int V, int e, int Q, int[][] edges, int[][] queries) {
		// Write your code here
		int[][] dp = new int[V+1][V+1];
		final int INF = Integer.MAX_VALUE;
		for (int idx=1; idx<=V; idx++) {Arrays.fill(dp[idx], INF); dp[idx][idx]=0;}

		for (int[] edge : edges) {
			int src = edge[0], dest=edge[1], wgt=edge[2];

			dp[src][dest]=Math.min(dp[src][dest], wgt);
			dp[dest][src]=Math.min(dp[dest][src], wgt);
		}

		for (int k=1; k<=V; k++) {
			for (int i=1; i<=V; i++) {
				for (int j=1; j<=V; j++) {
					if (dp[i][k]!=INF && dp[k][j]!=INF) {
						dp[i][j]=Math.min(dp[i][j], dp[i][k]+dp[k][j]);
					}
				}
			}
		}

		int[] result=new int[Q];
		for (int i=0; i<Q; i++) {
			int src=queries[i][0], dest=queries[i][1];

			result[i]=(dp[src][dest]==INF?-1:dp[src][dest]);
		}

		return result;
	}
}
