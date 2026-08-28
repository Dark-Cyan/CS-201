public class DNAMaxNucleotide {
      public String max(String[] strands, String nuc) {
            String maxString = "";
            int maxCount = 1;
            int maxLength = 0;
            for (String strand : strands){
                  int count = 0;
                  for (int i = 0; i < strand.length(); i++){
                        if (strand.substring(i, i+1).equals(nuc)){
                              count++;
                        }
                  }
                  if (count > maxCount || (count == maxCount && strand.length() > maxLength)){
                        maxString = strand; 
                        maxCount = count;
                        maxLength = strand.length();
                  }
            }
            return maxString;
    }
}