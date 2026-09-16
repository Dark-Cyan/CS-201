import java.util.HashMap;

public class Anonymous { // Time Complexity of O(n^2)
    public int howMany(String[] headlines, String[] messages) {
        // Get Counts of Letters
        HashMap<String, Integer> letters = new HashMap<>();
        for (String headline : headlines){
            for (int i = 0; i < headline.length(); i++){
                String letter = headline.substring(i, i+1).toLowerCase();
                if (!letter.equals(" ")){
                    if (letters.containsKey(letter)){
                        letters.put(letter, letters.get(letter) + 1);
                    } else {
                        letters.put(letter, 1);
                    }
                }
            }
        }

        int count = 0;
        HashMap<String, Integer> mLetters = new HashMap<>();
        for (String message : messages){
            boolean canWrite = true;
            for (int i = 0; i < message.length(); i++){
                String letter = message.substring(i, i+1).toLowerCase();
                if (!letter.equals(" ")){
                    if (mLetters.containsKey(letter)){
                        mLetters.put(letter, mLetters.get(letter) + 1);
                    } else {
                        mLetters.put(letter, 1);
                    }
                }
            }

            for (String mLetter : mLetters.keySet()){
                if (letters.containsKey(mLetter)){
                    if (letters.get(mLetter) < mLetters.get(mLetter)){
                        canWrite = false;
                    }
                } else {
                    canWrite = false;
                }
            }
            if (canWrite){
                count++;
            }
            mLetters.clear();
        }
        return count;
    }
}