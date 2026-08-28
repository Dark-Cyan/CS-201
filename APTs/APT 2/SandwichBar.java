import java.util.HashMap;

public class SandwichBar {
        public int whichOrder(String[] available, String[] orders){
            HashMap<String, Integer> ingredients = new HashMap<>();
            for (String ingredient : available){
                if (!ingredients.containsKey(ingredient)){
                    ingredients.put(ingredient, 1);
                }
            }

            for (int i = 0; i < orders.length; i++){
                String[] necessary = orders[i].split(" ");
                boolean match = true;
                for (String nec : necessary){
                    if (!ingredients.containsKey(nec)){
                        match = false;
                    }
                }
                if (match){
                    return i;
                }
            }
        return -1; 
    }
}
