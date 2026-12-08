import java.util.*;
public class Solution {
    public static List<Integer> compareTriplets(List<Integer> a, List<Integer> b) {
        int al = 0, bo = 0;
        for (int i = 0; i < 3; i++) { if (a.get(i) > b.get(i)) al++; else if (a.get(i) < b.get(i)) bo++; }
        return Arrays.asList(al, bo);
    }
}
