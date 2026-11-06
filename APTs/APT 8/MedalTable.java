import java.util.*;

public class MedalTable {
    public String[] generate(String[] results) {
        HashMap<String, ArrayList<Integer>> medals = new HashMap<>();
        for (String result : results){
            String[] countries = result.split(" ");
            for (int i = 0; i < countries.length; i++){
                // Should've Saved .get as a Variable
                medals.putIfAbsent(countries[i], new ArrayList<>());
                while (medals.get(countries[i]).size() < 3){
                    medals.get(countries[i]).add(0);
                }

                medals.get(countries[i]).set(i, medals.get(countries[i]).get(i) + 1);
            }
        }

        ArrayList<Map.Entry<String, ArrayList<Integer>>> sorted = new ArrayList<>(medals.entrySet());
        Collections.sort(sorted, (e1, e2) -> e1.getKey().compareTo(e2.getKey()));
        Collections.sort(sorted, (e1, e2) -> Integer.compare(e2.getValue().get(2), e1.getValue().get(2)));
        Collections.sort(sorted, (e1, e2) -> Integer.compare(e2.getValue().get(1), e1.getValue().get(1)));
        Collections.sort(sorted, (e1, e2) -> Integer.compare(e2.getValue().get(0), e1.getValue().get(0)));

        String[] ans = new String[sorted.size()];
        for (int i = 0; i < ans.length; i++){
            ans[i] = "%s %d %d %d".formatted(sorted.get(i).getKey(), sorted.get(i).getValue().get(0), sorted.get(i).getValue().get(1), sorted.get(i).getValue().get(2));
        }
        return ans;
    }
}