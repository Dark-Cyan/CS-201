import java.util.*;

public class SyllableSorting {
    public String[] sortWords(String[] words) {
        HashSet<Character> vowelSet = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        HashMap<String, ArrayList<String>> sylMap = new HashMap<>();
        for (String word : words){
            sylMap.put(word, new ArrayList<>());
            StringBuilder syl = new StringBuilder("" + word.charAt(0));
            for (int i = 1; i < word.length(); i++){
                if (!vowelSet.contains(word.charAt(i)) && vowelSet.contains(word.charAt(i - 1))){
                    sylMap.get(word).add(syl.toString());
                    syl.setLength(0);
                }
                syl.append(word.charAt(i));
            }
            sylMap.get(word).add(syl.toString());
            StringBuilder why = new StringBuilder(String.join(" ", sylMap.get(word)));

            Collections.sort(sylMap.get(word), (s1, s2) -> s1.compareTo(s2));

            syl.setLength(0);
            syl = new StringBuilder(String.join(" ", sylMap.get(word)));
            sylMap.get(word).clear();
            sylMap.get(word).add(syl.toString());
            sylMap.get(word).add(why.toString());
        }

        ArrayList<String> sorted = new ArrayList<>(Arrays.asList(words));
        Collections.sort(sorted, (s1, s2) -> (sylMap.get(s1).get(1).compareTo(sylMap.get(s2).get(1)))); // Stupid Sort by Default Syllable Orientation != Sort Strings
        Collections.sort(sorted, (s1, s2) -> (sylMap.get(s1).get(0).compareTo(sylMap.get(s2).get(0))));
        return sorted.toArray(new String[0]);
    }
}

