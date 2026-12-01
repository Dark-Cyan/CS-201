import java.util.*;

public class OlympicCandles{
    public int numberOfNights(int[] candles){
        int nc = candles.length;
        for (int night = 1; night <= nc; night++){
            Arrays.sort(candles);
            for (int index = nc - 1; index >= nc - night; index--){
                if (candles[index] == 0) return night - 1;
                candles[index]--;
            }
        }
        return nc;
    }
}
