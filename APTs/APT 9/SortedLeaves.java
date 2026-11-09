import java.util.*;

public class SortedLeaves {
    public String[] values(TreeNode tree) {
        if (tree == null) return new String[0];
        if (tree.left == null && tree.right == null) return new String[] {"" + (char) tree.info};
        ArrayList<String> sorter = new ArrayList<>();
        sorter.addAll(Arrays.asList(values(tree.left)));
        sorter.addAll(Arrays.asList(values(tree.right)));
        Collections.sort(sorter);
        return sorter.toArray(new String[0]);
    }
}