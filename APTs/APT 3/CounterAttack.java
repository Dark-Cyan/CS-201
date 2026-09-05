import java.util.HashMap;

public class CounterAttack {
    public int[] analyze(String str, String[] words) {
        HashMap<String, Integer> occurences = new HashMap<>();
        String[] stringWords = str.split(" ");
        for (String word : stringWords){
            if (occurences.containsKey(word)){
                occurences.put(word, occurences.get(word) + 1);
            } else {
                occurences.put(word, 1);
            }
        }
        int[] ans = new int[words.length];
        for (int i = 0; i < words.length; i++){
            String word = words[i];
            if (occurences.containsKey(word)){
                ans[i] = occurences.get(word);
            } else {
                ans[i] = 0;
            }
            
        }
        return ans;
    }
}