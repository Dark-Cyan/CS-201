public class TxMsg {
    public String getMessage(String original) {
        boolean consonants = false;
        String[] words = original.split(" ");
        String shortened = "";
        String temp = "";
        for (String word : words){
            for (int i = 0; i < word.length(); i++){
                if ((word.charAt(i) == 'a' || word.charAt(i) == 'e' || word.charAt(i) == 'i' || word.charAt(i) == 'o' || word.charAt(i) == 'u') && !consonants){
                    temp += word.substring(i, i+1);
                } else if (!(word.charAt(i) == 'a' || word.charAt(i) == 'e' || word.charAt(i) == 'i' || word.charAt(i) == 'o' || word.charAt(i) == 'u') && !consonants){
                    consonants = true;
                    temp = word.substring(i, i+1);
                } else if ((word.charAt(i-1) == 'a' || word.charAt(i-1) == 'e' || word.charAt(i-1) == 'i' || word.charAt(i-1) == 'o' || word.charAt(i-1) == 'u') && !(word.charAt(i) == 'a' || word.charAt(i) == 'e' || word.charAt(i) == 'i' || word.charAt(i) == 'o' || word.charAt(i) == 'u')){
                    temp += word.substring(i, i+1);
                }
            }
            if (!shortened.isEmpty()){
                shortened += " ";
            }
            shortened += temp;
            temp = "";
            consonants = false;
        }
        return shortened;
    }
}