import java.util.HashMap;

public class Compound {
    public int getWeight(String comp, String atomics) {
        // Annoying First Part
        HashMap<Character,Integer> weights = new HashMap<>();
        String[] sep = atomics.split(",");
        for (String s : sep){
            String[] atomWeight = s.split(":");
            weights.put(atomWeight[0].charAt(0), Integer.valueOf(atomWeight[1]));
        }

        int ans = 0;
        int temp = 0;
        for (char atom : comp.toCharArray()){
            if (Character.isDigit(atom)){
                ans += temp * Character.getNumericValue(atom);
                temp = 0;
            } else if (Character.isAlphabetic(atom)){
                ans += temp;
                temp = weights.get(atom);
            }
        }
        ans += temp;
        return ans;
    }
}