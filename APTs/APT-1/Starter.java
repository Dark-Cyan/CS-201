import java.util.HashMap; // Learned a thing or two from Leetcode

public class Starter {
    public int begins(String[] words, String first) {
        int count = 0;
        HashMap<String, Integer> seen = new HashMap<>();
        for (String word : words){
            if (!seen.containsKey(word)){
                if (word.charAt(0) == first.charAt(0)){
                    count++;
                }
                seen.put(word, 1);
            }
        }
        return count;
    }
}