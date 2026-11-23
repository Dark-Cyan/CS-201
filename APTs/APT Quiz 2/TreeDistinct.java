import java.util.*;

public class TreeDistinct {
    public int distinct(TreeNode tree) {
        HashSet<Integer> distinct = getNodeValues(tree);
        return distinct.size();
    }

    public HashSet<Integer> getNodeValues(TreeNode t){
        if (t == null) return new HashSet<>();
        HashSet<Integer> lVals = getNodeValues(t.left);
        HashSet<Integer> rVals = getNodeValues(t.right);
        for (int val : rVals){
            lVals.add(val);
        }
        lVals.add(t.info);
        return lVals;
    }
}
