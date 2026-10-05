
import java.util.ArrayList;
import java.util.HashSet;

public class EndOfWords {
    public String[] filter(String[] words){ // O(n)
        HashSet<Character> used = new HashSet<>();
        ArrayList<String> startEnd = new ArrayList<>();
        for (String word : words){
            if (word.charAt(0) == word.charAt(word.length()-1) && (!used.contains(word.charAt(0)))){
                startEnd.add(word);
                used.add((Character)word.charAt(0));
            }
        }
        return startEnd.toArray(new String[0]);
    }
}
