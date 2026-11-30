import java.util.*;

public class UniqueTreeValues {
    public int[] unique(TreeNode root) {
        if (root == null) return new int[0];
        int[] leftUniq = unique(root.left);
        int[] rightUniq = unique(root.right);
        TreeSet<Integer> uniq = new TreeSet<>();
        uniq.add(root.info);
        for (int val : leftUniq) uniq.add(val);
        for (int val : rightUniq) uniq.add(val);

        int[] ans = new int[uniq.size()];
        int i = 0;
        for (int val : uniq) ans[i++] = val;
        return ans;
    }
}
