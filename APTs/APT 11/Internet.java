import java.util.*;


public class Internet {
    public int articulationPoints(String[] routers) {
        // Map is Done
        HashMap<Integer, ArrayList<Integer>> connections = new HashMap<>();
        for (int i = 0; i < routers.length; i++){
            connections.put(i, new ArrayList<>());
            for (String connection : routers[i].split(" ")) connections.get(i).add(Integer.valueOf(connection));
        }

        // Check if All Values Reachable
        int ans = 0;
        for (int i = 0; i < routers.length; i++){
            HashMap<Integer, ArrayList<Integer>> removed = new HashMap<>(connections);
            removed.remove(i);
            if (i == 0) if (!connected(removed, new HashSet<>(), 1)) ans++;
            if (!connected(removed, new HashSet<>(), 0)) ans++;
        }
        return ans;
    }

    public boolean connected(HashMap<Integer, ArrayList<Integer>> routers, HashSet<Integer> visited, int current){
        if (visited.contains(current) || !routers.containsKey(current)) return true;
        visited.add(current);
        for (int connection : routers.get(current)) connected(routers, visited, connection);
        if (routers.size() == visited.size()) return true;
        return false;
    }
}
