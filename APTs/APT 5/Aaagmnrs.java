import java.util.*;

public class Aaagmnrs {
    public String[] anagrams(String[] phrases) { // Recently discovered I could use sort to check anagram
        ArrayList<String> ans = new ArrayList<>();
        ArrayList<HashMap<Character, Integer>> charCounts = new ArrayList<>();
        for (int i = 0; i < phrases.length; i++){
            charCounts.add(new HashMap<>());
            for (char c : phrases[i].toLowerCase().toCharArray()){
                if (c == ' ') continue;
                charCounts.get(i).put(c, charCounts.get(i).getOrDefault(c, 0) + 1);
            }
            boolean anagram = false;
            for (int j = 0; j < charCounts.size() - 1; j++){
                if (charCounts.get(j).equals(charCounts.get(i))){
                    anagram = true;
                    break;
                }
            }
            if (!anagram){
                ans.add(phrases[i]);
            }
        }
        return ans.toArray(new String[0]);
    }
}