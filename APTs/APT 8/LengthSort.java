import java.util.*;

public class LengthSort {
    public String[] rearrange(String[] values){
        ArrayList<String> sorted = new ArrayList<>(Arrays.asList(values));
        Collections.sort(sorted, (s1, s2) -> s1.compareTo(s2));
        Collections.sort(sorted, (s1, s2) -> Integer.compare(s1.length(), s2.length()));
        return sorted.toArray(new String[0]);
    }
}
