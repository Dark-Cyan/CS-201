
import java.util.*;

public class Consensus {
    public String consensus(String[] words){
        String ans = new String();
        for (int i = 0; i < words[0].length(); i++){
            HashMap<Character, Integer> appearances = new HashMap<>();
            for (int j = 0; j < words.length; j++){
                int val = appearances.getOrDefault(words[j].charAt(i), 0);
                appearances.put(words[j].charAt(i), val+1);
            }
            int max = 0;
            char maxChar = 'z';
            for (Map.Entry<Character, Integer> ent : appearances.entrySet()){
                if (ent.getValue() > max || (ent.getValue() == max && ent.getKey() < maxChar)){
                    max = ent.getValue();
                    maxChar = ent.getKey();
                }
            }
            ans += maxChar;
        }
        return ans;
    }
}