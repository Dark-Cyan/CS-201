import java.util.HashMap;

public class Encryption {
    public String encrypt(String message){
        HashMap<Character, Character> cipher = new HashMap<>();
        String encoded = "";
        for (int i = 0; i < message.length(); i++){
            cipher.put(message.charAt(i), cipher.getOrDefault(message.charAt(i),(char)(97 + cipher.size())));
            encoded += cipher.get(message.charAt(i));
        }
        return encoded; 
    }
}