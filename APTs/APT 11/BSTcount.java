import java.util.*;

public class BSTcount {
    HashMap<Integer, Long> map = new HashMap<>();
    public long howMany(int[] values) {
        return helper(values.length);
    }

    public long helper(int n){
        if (n == 0) return 1;
        if (map.containsKey(n)) return map.get(n);
        long total = 0;
        for (int i = 0; i <= n-1; i++){
            long left = helper(i);
            long right = helper(n - i - 1);
            total += left * right;
        }
        map.put(n, total);
        return total;
    }
}