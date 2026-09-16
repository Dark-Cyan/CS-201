import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class MemberCheck {
    public String[] whosDishonest(String[] club1, String[] club2, String[] club3) {
        ArrayList<HashSet<String>> clubs = new ArrayList<>();
        HashSet<String> members1 = new HashSet<>(Arrays.asList(club1));
        HashSet<String> members2 = new HashSet<>(Arrays.asList(club2));
        HashSet<String> members3 = new HashSet<>(Arrays.asList(club3));
        clubs.add(members1);
        clubs.add(members2);
        clubs.add(members3);
        ArrayList<String> repeats = new ArrayList<>();
        for (int i = 0; i < clubs.size(); i++){
            for (String member : clubs.get(i)){
                boolean multiple = false;
                for (int j = 0; j < clubs.size(); j++){
                    HashSet<String> otherClub = clubs.get(j);
                    if (i == j){
                        continue;
                    } else if (otherClub.contains(member)){
                        multiple = true;
                        otherClub.remove(member);
                        clubs.set(j, otherClub);
                    }
                }
                if (multiple){
                    repeats.add(member);
                }
            }
        }
        repeats.sort(null);
        return repeats.toArray(new String[0]);
    }
}