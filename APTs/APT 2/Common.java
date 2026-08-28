import java.util.HashMap;

public class Common {
    public int count (String a, String b) {
        // Could do O(n^2) with nested checking but that's boring so O(n)
        int match = 0;
        HashMap<Character, Integer> letters = new HashMap<>();
        for (int i = 0; i < a.length(); i++){
            if (!letters.containsKey(a.charAt(i))){
                letters.put(a.charAt(i), 0);
            } 
            letters.put(a.charAt(i), letters.get(a.charAt(i))+1);
        }

        for (int i = 0; i < b.length(); i++){
            if (letters.containsKey(b.charAt(i))){
                match++;
                letters.put(b.charAt(i), letters.get(b.charAt(i))-1);
                if (letters.get(b.charAt(i)) == 0){
                    letters.remove(b.charAt(i));
                }
            }
        }
        return match;
    }
}
