public class PairDown {
    public int[] fold(int[] list) {
        int[] ans = new int[(int)(list.length / 2.0 + 0.5)];
        for (int i = 1; i <= list.length; i+=2){
            int edge = 0;
            if (i != list.length){
                edge = list[i];
            }
            ans[(i-1)/2] = list[i-1] + edge;
        }
        return ans;
    }
}