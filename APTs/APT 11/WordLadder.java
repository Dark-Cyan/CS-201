import java.util.*;

public class WordLadder {
    public String ladderExists(String[] words, String from, String to) { // Final APT
        HashSet<String> visited = new HashSet<>();
        Queue<String> q = new LinkedList<>();
        int innerRungs = -1;
        q.add(from);
        while (!q.isEmpty()) {
            String curr = q.remove();
            innerRungs++;
            if (innerRungs != 0 && oneApart(curr, to)) return "ladder";
            for (String word : words){
                if (!visited.contains(word) && oneApart(curr, word)){
                    q.add(word);
                    visited.add(word);
                }
            }
        }
        return "none";
    }

    public boolean oneApart(String s1, String s2){
        int diff = 0;
        for (int i = 0; i < s1.length(); i++) if (s1.charAt(i) != s2.charAt(i)) diff++;
        if (diff == 1) return true;
        return false;
    }
}