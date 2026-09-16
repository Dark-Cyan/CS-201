public class SoccerLeagues {
    public int[] points(String[] matches) {
        int[] scores = new int[matches.length];
        for (int i = 0; i < matches.length; i++){
            for (int j = 0; j < matches[i].length(); j++){
                char result = matches[i].charAt(j);
                if (result == 'W'){
                    scores[i] += 3;
                } else if (result == 'D'){
                    scores[i]++;
                    scores[j]++;
                } else if (result == 'L'){
                    scores[j] += 3;
                }
            }
        }
        return scores;
    }
}