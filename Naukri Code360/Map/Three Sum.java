import java.util.*;
public class Solution {
    public static List<List< Integer > > triplet(int N, int []arr) {
        // Write your code here.
        List<List<Integer>> result=new ArrayList<>();
        Arrays.sort(arr);

        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<String> set = new HashSet<>();
        for (int idx=0; idx<N; idx++) {
            int val = arr[idx];
            map.putIfAbsent(val, new ArrayList<>());
            map.get(val).add(idx);
        }

        for (int lt=0; lt<N; lt++) {
            for (int rt=lt+1; rt<N; rt++) {
                int sum = arr[lt] + arr[rt];

                if (map.containsKey(-sum)) {
                    for (int idx : map.get(-sum)) {
                        if (idx==lt || idx==rt) {
                            continue;
                        }

                        List<Integer> temp = new ArrayList<>();
                        temp.add(arr[lt]); temp.add(arr[rt]); temp.add(-sum);

                        Collections.sort(temp);
                        StringBuilder sb = new StringBuilder();
                        for (int num : temp) {
                            sb.append(num).append("_");
                        }

                        if (!set.contains(sb.toString())) {
                            set.add(sb.toString());
                            result.add(new ArrayList<>(temp));
                        }

                        while (rt+1<N && arr[rt]==arr[rt+1]) {
                            rt++;
                        }

                        break;
                    }
                }
            }
        }

        return result;
    }
}