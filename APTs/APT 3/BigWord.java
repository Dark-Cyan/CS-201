import java.util.ArrayList;

public class BigWord {
    public String most(String[] sentences) {
        // This program is heavily time inefficient but it works (or should)
        // Could have made hashMap into ArrayList with better sorting
        ArrayList<String> words = new ArrayList<>();
        ArrayList<Integer> wordOccurences = new ArrayList<>();
        for (String sentence : sentences){
            String[] sent = sentence.split(" ");
            for (String S : sent){
                String s = S.toLowerCase();
                if (words.contains(s)){
                    int idx = words.indexOf(s);
                    wordOccurences.set(idx, wordOccurences.get(idx) + 1);
                    // BUBBLE SORT 
                    String tempWrd;
                    int tempOcc;
                    for (int i = idx; i > 0; i--){
                        if (wordOccurences.get(i) > wordOccurences.get(i-1)){
                            tempWrd = words.get(i-1);
                            tempOcc = wordOccurences.get(i-1);
                            words.set(i-1, words.get(i));
                            wordOccurences.set(i-1, wordOccurences.get(i));
                            words.set(i, tempWrd);
                            wordOccurences.set(i, tempOcc);
                        }
                    }
                } else {
                    words.add(s);
                    wordOccurences.add(1);
                }
            }
        }
        return words.get(0);
    }
}