public class TrueSpace {
    public long calculateSpace(int[] sizes, int clusterSize) {
        long space = 0;
        for (int size : sizes){
            space += Math.ceil(size * 1.0 / clusterSize) * clusterSize;
        }
        return space;
    }
}