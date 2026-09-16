import java.util.HashMap;

public class IsomorphicWords {
    public int countPairs(String[] words) { // Awful Time Complexity O(n^2 * m)
        int count = 0;
        HashMap<Character, Character> cipher = new HashMap<>();
        // Repeat for first term
        for (int i = 0; i < words.length; i++){
            // Repeat for second term
            for (int j = i + 1; j < words.length; j++){
                // Compare each character
                cipher.clear(); // Pain in my ass
                boolean can = true;
                for (int k = 0; k < words[i].length(); k++){
                    char letter1 = words[i].charAt(k);
                    char letter2 = words[j].charAt(k);
                    if ((!cipher.containsKey(letter1) && !cipher.containsValue(letter2)) || (cipher.containsKey(letter1) && cipher.get(letter1) == letter2)){
                        cipher.put(letter1, letter2);
                    } else {
                        can = false;
                        break;
                    }
                }
                if (can){
                    count++;
                }
            }
        }
        return count;
    }
}