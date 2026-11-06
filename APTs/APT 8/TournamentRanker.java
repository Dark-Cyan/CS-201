import java.util.*;

public class TournamentRanker  {
    public String[] rankTeams(String[] names, String[] lostTo) {
        HashMap<String, Integer> points = new HashMap<>();
        HashMap<String, String> lossMap = new HashMap<>();
        ArrayList<String> sorted = new ArrayList<>(Arrays.asList(names));
        for (int i = 0; i < lostTo.length; i++){
            points.put(lostTo[i], points.getOrDefault(lostTo[i], 0) + 1);
            lossMap.put(names[i], lostTo[i]);
        }

        Collections.sort(sorted, (s1, s2) -> (compare(s1, s2, points, lossMap)));
        return sorted.toArray(new String[0]);
    }

    public int compare(String s1, String s2, HashMap<String, Integer> points, HashMap<String, String> lossMap){
        int c = Integer.compare(points.getOrDefault(s2, 0), points.getOrDefault(s1, 0));
        if (c != 0) return c;
        return compare(lossMap.get(s1), lossMap.get(s2), points, lossMap);
    }

    // A fun idea but hard to utilize
    public TreeNode determineTree(String[] names, String[] lostTo){
        TreeNode left, right;
        String winner;
        if (names.length == 2){
            left = new TreeNode(names[0]);
            right = new TreeNode(names[1]);
            winner = (names[1].equals(lostTo[0])) ? names[1] : names[0];
            return new TreeNode(winner, left, right);
        }
        
        left = determineTree(Arrays.copyOfRange(names, 0, names.length/2), Arrays.copyOfRange(lostTo, 0, lostTo.length/2));
        right = determineTree(Arrays.copyOfRange(names, names.length/2, names.length), Arrays.copyOfRange(lostTo, lostTo.length/2, lostTo.length));
        winner = (right.info.equals(lostTo[Arrays.asList(names).indexOf(left.info)])) ? right.info : left.info;
        return new TreeNode(winner, left, right);
    }

    public class TreeNode {
        String info;
        TreeNode left;
        TreeNode right;
        TreeNode(String x){
            info = x;
        }
        TreeNode(String x, TreeNode left, TreeNode right){
            info = x;
            this.left = left;
            this.right = right;
        }
    }
}
