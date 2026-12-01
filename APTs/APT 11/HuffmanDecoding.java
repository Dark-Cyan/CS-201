import java.util.*;

public class HuffmanDecoding {
    public String decode(String archive, String[] dictionary) {
        HashMap<String, Character> translator = new HashMap<>();
        for (int i = 0; i < dictionary.length; i++) translator.put(dictionary[i], (char) (i + 65));
        StringBuilder sb = new StringBuilder();
        StringBuilder ans = new StringBuilder();
        for (char ch : archive.toCharArray()){
            sb.append(ch);
            if (translator.containsKey(sb.toString())){
                ans.append(translator.get(sb.toString()));
                sb.setLength(0);
            }
        }
        return ans.toString();
    }
}