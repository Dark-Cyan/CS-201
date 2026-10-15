import java.util.*;

public class SetAside {
    public String common(String[] list) { // O(n^2) which is ok but awful space complexity
        ArrayList<HashSet<String>> newList = new ArrayList<>();
        ArrayList<String> include = new ArrayList<>();
        for (String line : list){
            newList.add(new HashSet<>(Arrays.asList(line.split(" "))));
        }
        for (String word : newList.get(0)){
            boolean all = true;
            for (HashSet<String> hash : newList){
                if (!hash.contains(word)){
                    all = false;
                    break;
                }
            }
            if (all) include.add(word); 
        }
        Collections.sort(include);
        return String.join(" ", include);
    }
}