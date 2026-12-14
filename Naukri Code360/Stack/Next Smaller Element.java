import java.util.*;
import java.io.*;

public class Solution{
    static ArrayList<Integer> nextSmallerElement(ArrayList<Integer> arr, int N){
        // Write your code here.
        ArrayList<Integer> result = new ArrayList<>();
        Stack<Integer> stk= new Stack<>();

        for (int idx=N-1; idx>=0; idx--) {
            while (!stk.isEmpty() && stk.peek()>=arr.get(idx)) {
                stk.pop();
            }
            result.add(stk.isEmpty() ? -1 : stk.peek());
            stk.push(arr.get(idx));
        }

        Collections.reverse(result);
        return result;
    }
}