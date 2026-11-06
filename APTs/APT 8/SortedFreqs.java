import java.util.*;

public class SortedFreqs {
    public int[] freqs(String[] data) {
        HashMap<String, Integer> freqMap = new HashMap<>();
        for (String d : data){
            freqMap.put(d, freqMap.getOrDefault(d, 0) + 1);
        }

        ArrayList<Map.Entry<String, Integer>> sorted = new ArrayList<>(freqMap.entrySet());
        Collections.sort(sorted, (e1, e2) -> e1.getKey().compareTo(e2.getKey()));
        
        int[] ans = new int[sorted.size()];
        for (int i = 0; i < ans.length; i++){
            ans[i] = sorted.get(i).getValue();
        }
        return ans;
    }
}