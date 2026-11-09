public class HeightLabel {
    public TreeNode rewire(TreeNode t) {
        if (t == null) return null;
        TreeNode l = rewire(t.left);
        TreeNode r = rewire(t.right);
        int lInfo = (l == null) ? 0 : l.info;
        int rInfo = (r == null) ? 0 : r.info;
        return new TreeNode(Math.max(lInfo, rInfo) + 1, l, r);
    }
}