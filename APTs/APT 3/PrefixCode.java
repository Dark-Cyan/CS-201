import java.util.HashMap;

public class PrefixCode { 
    public String isOne(String[] words) { // O(n^2) Genuinely Awful Code
        HashMap<String, Integer> prefixes = new HashMap<>();
        for (int i = 0; i < words.length; i++){
            for (int j = 1; j <= words[i].length(); j++){
                String prefix = words[i].substring(0, j);
                if (prefixes.containsKey(prefix)){
                    prefixes.put(prefix, prefixes.get(prefix) + 1);
                } else {
                    prefixes.put(prefix, 1);
                }
            }
        }
        for (int i = 0; i < words.length; i++){
            for (int j = 1; j <= words[i].length(); j++){
                String prefix = words[i].substring(0, j);
                int occurrences = prefixes.get(prefix);
                if (occurrences == 1){
                    prefixes.remove(prefix);
                } else {
                    prefixes.put(prefix, occurrences - 1);
                }
            }
            if (prefixes.containsKey(words[i])){
                return String.format("No, %d", i);
            }
            for (int j = 1; j <= words[i].length(); j++){
                String prefix = words[i].substring(0, j);
                if (prefixes.containsKey(prefix)){
                    prefixes.put(prefix, prefixes.get(prefix) + 1);
                } else {
                    prefixes.put(prefix, 1);
                }
            }
        }
        return "Yes";
    }
}