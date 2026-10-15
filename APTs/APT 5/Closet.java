import java.util.*;

public class Closet {
    public String anywhere(String[] list) {
        HashSet<String> appear = new HashSet<>();
        for (String line : list){
            for (String word : line.split(" ")){
                appear.add(word);
            }
        }
        ArrayList<String> ans = new ArrayList<>(appear);
        Collections.sort(ans);
        return String.join(" ", ans);
    }
}