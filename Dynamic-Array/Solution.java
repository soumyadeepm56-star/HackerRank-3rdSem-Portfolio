import java.util.*;
public class Solution {
    public static List<Integer> dynamicArray(int n, List<List<Integer>> queries) {
        List<List<Integer>> seqs = new ArrayList<>();
        for (int i = 0; i < n; i++) seqs.add(new ArrayList<>());
        List<Integer> ans = new ArrayList<>();
        int last = 0;
        for (List<Integer> q : queries) {
            int t = q.get(0), x = q.get(1), y = q.get(2), idx = (x ^ last) % n;
            if (t == 1) seqs.get(idx).add(y);
            else if (t == 2) { List<Integer> s = seqs.get(idx); last = s.get(y % s.size()); ans.add(last); }
        }
        return ans;
    }
}
