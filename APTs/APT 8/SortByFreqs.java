import java.util.*;

public class SortByFreqs {
    public String[] sort(String[] data) {
        HashMap<String, Integer> freq = new HashMap<>();
        for (String value : data){
            freq.put(value, freq.getOrDefault(value, 0) + 1);
        }

        ArrayList<String> sorted = new ArrayList<>(new HashSet(Arrays.asList(data)));
        Collections.sort(sorted, (s1, s2) -> s1.compareTo(s2));
        Collections.sort(sorted, (s1, s2) -> Integer.compare(freq.get(s2), freq.get(s1)));
        return sorted.toArray(new String[0]);
    }
}