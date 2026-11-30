import java.util.*;

public class AllPaths {
    public String[] paths(TreeNode t) {
        if (t == null) return new String[0];
        if (t.left == null && t.right == null) return new String[]{String.format("%d", t.info)};
        String[] leftPaths = paths(t.left);
        String[] rightPaths = paths(t.right);
        String[] allPaths = new String[leftPaths.length + rightPaths.length];
        for (int i = 0; i < leftPaths.length; i++) allPaths[i] = String.format("%d->%s", t.info, leftPaths[i]);
        for (int i = 0; i < rightPaths.length; i++) allPaths[leftPaths.length + i] = String.format("%d->%s", t.info, rightPaths[i]);

        //Sorting
        ArrayList<String> sorter = new ArrayList<>(Arrays.asList(allPaths));
        Collections.sort(sorter, (s1, s2) -> s1.compareTo(s2));
        return sorter.toArray(new String[0]);
    }
}