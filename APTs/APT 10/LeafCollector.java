import java.util.*;

public class LeafCollector { // Easier if One Method for Getting Leaves, One for Removing Leaves
    public String[] getLeaves(TreeNode tree) {
        ArrayList<String> rounds = new ArrayList<String>();
        while (tree.left != null || tree.right != null) {
            double[] trial = popLeaves(tree);
            String[] values = new String[trial.length];
            for (int i = 0; i < trial.length; i++) values[i] = "" + (int) trial[i];
            rounds.add(String.join(" ", Arrays.asList(values)));
        }
        rounds.add("" + (int) tree.info);
        return rounds.toArray(new String[0]);
    }

    public double[] popLeaves(TreeNode tree){
        if (tree == null) return new double[0];
        double[] leftPopped = popLeaves(tree.left);
        double[] rightPopped = popLeaves(tree.right);
        if (leftPopped.length == 0 && rightPopped.length == 0) return new double[]{tree.info + 0.1};
        if (leftPopped.length == 1 && leftPopped[0] > (int) leftPopped[0]) tree.left = null;
        if (rightPopped.length == 1 && rightPopped[0] > (int) rightPopped[0]) tree.right = null;
        double[] popped = new double[leftPopped.length + rightPopped.length];
        for (int i = 0; i < leftPopped.length; i++) popped[i] = (int) leftPopped[i];
        for (int i = 0; i < rightPopped.length; i++) popped[leftPopped.length + i] = (int) rightPopped[i];
        return popped;
    }
}