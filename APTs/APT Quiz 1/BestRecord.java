
import java.util.*;

public class BestRecord {
    public String best(String[] games) { // Easier than Second Level
        HashMap<String, Integer> records = new HashMap<>();
        for (String game : games){
            String[] teams = game.split("-");
            records.put(teams[0], records.getOrDefault(teams[0], 0) + 1);
            records.put(teams[1], records.getOrDefault(teams[1], 0) - 1);
        }
        ArrayList<Map.Entry<String, Integer>> sorted = new ArrayList<>(records.entrySet());
        sorted.sort(Map.Entry.comparingByValue());
        return sorted.get(sorted.size() - 1).getKey() + ":" + sorted.get(sorted.size() - 1).getValue();
    }
}