
import java.util.ArrayList;

public class Between {
    public String[] sandwiched(String[] words, int low, int high) {
        ArrayList<String> ans = new ArrayList<>();
        for (String word : words){
            if (word.length() >= low && word.length() <= high){
                ans.add(word);
            }
        }
        return ans.toArray(new String[0]);
    }
}