import java.util.ArrayList;

public class StringCuts {
    public String[] filter(String[] list, int minLength) {
        ArrayList<String> filtered = new ArrayList<>();
        for (String item : list){
            if (item.length() >= minLength && !filtered.contains(item)){
                filtered.add(item);
            }
        }
        return filtered.toArray(new String[0]);
    }
}