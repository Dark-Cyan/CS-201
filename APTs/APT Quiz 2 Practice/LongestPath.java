import java.util.*;

public class LongestPath { // Turned Out Decent
    public int[] longest(TreeNode t) {
        if (t == null) return new int[0];
        if (t.left == null && t.right == null) return new int[]{t.info};
        int[] leftPath = longest(t.left);
        int[] rightPath = longest(t.right);
        int[] newLPath = new int[leftPath.length + 1];
        int[] newRPath = new int[rightPath.length + 1];
        newLPath[0] = t.info;
        newRPath[0] = t.info;
        int lSum = t.info;
        int rSum = t.info;
        for (int i = 0; i < leftPath.length; i++){
            newLPath[i + 1] = leftPath[i];
            lSum += leftPath[i];
        }
        for (int i = 0; i < rightPath.length; i++){
            newRPath[i + 1] = rightPath[i];
            rSum += rightPath[i];
        }
        if (newLPath.length > newRPath.length || (newLPath.length == newRPath.length && lSum > rSum)) return newLPath;
        return newRPath;
    }
}
