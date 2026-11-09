public class LevelCount {
    public int count(TreeNode t, int level) {
        // Would be Fun to Use Breadth First Search
        if (t == null) return 0;
        if (level == 0) return 1;
        return count(t.left, level-1) + count(t.right, level-1);
    }
}
