import java.util.*;

public class LeafTrails {
    public String[] trails(TreeNode tree) {
        TreeMap<Integer, String> trailsMap = getTrails("", tree);
        return trailsMap.values().toArray(new String[0]);
    }

    public TreeMap<Integer, String> getTrails(String curPath, TreeNode tree){
        if (tree == null) return new TreeMap<>();
        if (tree.left == null && tree.right == null) {
            TreeMap<Integer, String> leaf = new TreeMap<>();
            leaf.put(tree.info, curPath);
            return leaf;
        }

        TreeMap<Integer, String> leftLeaves = getTrails(curPath + "0", tree.left);
        TreeMap<Integer, String> rightLeaves = getTrails(curPath + "1", tree.right);
        leftLeaves.putAll(rightLeaves);
        return leftLeaves;
    }
}