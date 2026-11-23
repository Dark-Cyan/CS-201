import java.util.*;

public class EZSort {
    public String[] sort(String[] list){
        HashMap<String, Integer> ezCount = new HashMap<>();
        for (String word : list){
            ezCount.put(word, 0);
            for (char letter : word.toCharArray()){
                if (letter == 'e' || letter == 'z') ezCount.put(word, ezCount.get(word) + 1);
            }
        }

        ArrayList<String> arList = new ArrayList(Arrays.asList(list));
        Collections.sort(arList, (s1, s2) ->  {
            int c = ezCount.get(s2) - ezCount.get(s1);
            if (c != 0) return c;
            return s1.compareTo(s2);
        });
        return arList.toArray(new String[0]);
    }
}