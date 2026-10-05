
import java.util.*;

public class SimpleHash {
    public String[] calculate(String[] list){
        HashMap<Integer, ArrayList<String>> hashCodes = new HashMap<>();
        for (String word : list){
            int val = 0;
            for (char ch : word.toCharArray()){
                val += (int)ch - 96;
            }
            if (!hashCodes.containsKey(val)){
                hashCodes.put(val, new ArrayList<>());
            }
            ArrayList<String> code = hashCodes.get(val);
            code.add(word);
        }

        ArrayList<Map.Entry<Integer, ArrayList<String>>> sorted = new ArrayList<>(hashCodes.entrySet());
        sorted.sort(Map.Entry.comparingByKey());
        ArrayList<String> ans = new ArrayList<>();
        for (Map.Entry<Integer, ArrayList<String>> ent : sorted){
            if (ent.getValue().size() > 2){
                ans.add(ent.getKey() + ":" + String.join(" ",ent.getValue()));
            }
        }
        return ans.toArray(new String[0]);
    }
}
