import java.util.*;

public class ScoreSort {
    public String[] rank(String[] names, ListNode scores) {
        HashMap<String, Integer> nScores = new HashMap<>();
        ListNode temp = scores;
        for (int i = 0; i < names.length; i++){
            nScores.put(names[i], nScores.getOrDefault(names[i], 0) + temp.info);
            temp = temp.next;
        }
        ArrayList<String> newNames = new ArrayList<>(new HashSet(Arrays.asList(names)));
        Collections.sort(newNames, (s1, s2) -> {
            int c = nScores.get(s2) - nScores.get(s1);
            if (c != 0) return c;
            return s1.compareTo(s2);
        });
        return newNames.toArray(new String[0]);
    }
}