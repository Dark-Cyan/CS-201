public class CirclesCountry {
    public int leastBorders(int[] x, int[] y, int[] r, int x1, int y1, int x2, int y2) {
        // Might be naive but could just check if starts or ends in the circles when it didn't start or end there
        int count = 0;
        for (int i = 0; i < x.length; i++){

            // Checks if start and end points switch being in and out of a circle
            if ((Math.sqrt((x1 - x[i])*(x1 - x[i]) + (y1 - y[i])*(y1 - y[i])) - r[i] <= 0 && Math.sqrt((x2 - x[i])*(x2 - x[i]) + (y2 - y[i])*(y2 - y[i])) - r[i] > 0) || (Math.sqrt((x1 - x[i])*(x1 - x[i]) + (y1 - y[i])*(y1 - y[i])) - r[i] > 0 && Math.sqrt((x2 - x[i])*(x2 - x[i]) + (y2 - y[i])*(y2 - y[i])) - r[i] <= 0)){
                count++;
            }
        }
        return count;  
    }
}