import java.util.*;

public class VerticalSums {
    public int[] sums(TreeNode tree) {
        HashMap<Integer, Integer> colSums = colSum(tree, 0);
        ArrayList<Map.Entry<Integer, Integer>> sorter = new ArrayList<>(colSums.entrySet());
        Collections.sort(sorter, (e1, e2) -> e1.getKey() - e2.getKey());
        int[] ans = new int[sorter.size()];
        for (int i = 0; i < sorter.size(); i++){
            ans[i] = sorter.get(i).getValue();
        }
        return ans;
    }

    public HashMap<Integer, Integer> colSum (TreeNode t, int col){
        if (t == null) return new HashMap<>();
        HashMap<Integer, Integer> lBranch = colSum(t.left, col - 1);
        HashMap<Integer, Integer> rBranch = colSum(t.right, col + 1);
        for (int key : rBranch.keySet()){
            lBranch.put(key, lBranch.getOrDefault(key, 0) + rBranch.get(key));
        }
        lBranch.put(col, lBranch.getOrDefault(col, 0) + t.info);
        return lBranch;
    }
}