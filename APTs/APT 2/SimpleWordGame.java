import java.util.HashMap;

public class SimpleWordGame {
    public int points(String[] player, String[] dictionary) {
        int score = 0;
        HashMap<String, Integer> dict = new HashMap<>();
        for (String word : dictionary){
            if (!dict.containsKey(word)){
                dict.put(word, 1);
            }
        }

        for (String remembered : player){
            if (dict.containsKey(remembered)){
                dict.remove(remembered);
                score += remembered.length() * remembered.length();
            }
        }
        return score;
    }
}