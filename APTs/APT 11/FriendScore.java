import java.util.*;

public class FriendScore {
    public int highestScore(String[] friends) {
        int[] scores = new int[friends.length];
        HashMap<Integer, HashSet<Integer>> oneFriend = new HashMap<>();
        for (int i = 0; i < friends.length; i++){
            oneFriend.put(i, new HashSet<>());
            for (int j = 0; j < friends[i].length(); j++) if (friends[i].charAt(j) == 'Y') oneFriend.get(i).add(j);
        }

        for (int i = 0; i < friends.length; i++){
            HashSet<Integer> current = new HashSet<>(oneFriend.get(i));
            for (int fr : oneFriend.get(i)) current.addAll(oneFriend.get(fr));
            current.remove(i);
            scores[i] = current.size();
        }
        Arrays.sort(scores);
        return scores[scores.length - 1];
    }
}