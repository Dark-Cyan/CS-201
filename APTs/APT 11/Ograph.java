import java.util.*;

public class Ograph { // Remarkably Similar to Internet.java
    public int[] components(String[] data) {
        HashMap<Integer, ArrayList<Integer>> connections = new HashMap<>();
        for (int i = 0; i < data.length; i++){
            connections.put(i, new ArrayList<>());
            for (String connection : data[i].split(" ")) connections.get(i).add(Integer.valueOf(connection));
        }

        PriorityQueue<Integer> temp = new PriorityQueue<>((i1, i2) -> i1 - i2);
        while (!connections.isEmpty()){
            HashSet<Integer> component = connected(connections, new HashSet<>(), Collections.min(connections.keySet()));
            temp.add(component.size());
            for (int val : component) connections.remove(val);
        }

        int[] ans = new int[temp.size()];
        for (int i = 0; i < ans.length; i++) ans[i] = temp.remove();
        return ans;
    }  

    public HashSet<Integer> connected(HashMap<Integer, ArrayList<Integer>> connections, HashSet<Integer> visited, int current){
        if (visited.contains(current)) return null;
        visited.add(current);
        for (int connection : connections.get(current)) connected(connections, visited, connection);
        return visited;
    }
}