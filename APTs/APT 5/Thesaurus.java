import java.util.*;

public class Thesaurus { // 
    public String[] edit(String[] entry) { // I don't even want to think of the time complexity
        HashMap<Integer, ArrayList<Integer>> connections;
        HashMap<Integer, Boolean> visited;
        ArrayList<String> ansList = new ArrayList<String>(Arrays.asList(entry));
        boolean first = true;

        while (!noMergeOpportunities(ansList) || first){
            first = false;
            connections = buildConnections(ansList);
            visited = buildVisited(ansList);

            // for (Map.Entry<String, ArrayList<String>> e : connections.entrySet()){
            //     String c = String.join(" ", e.getValue());
            //     System.out.printf("%s : %s", e.getKey(), c);
            //     System.out.print('\n');
            // }
            // System.out.print('\n');
            ArrayList<String> holder = new ArrayList<>();
            for (int i : connections.keySet()){
                if (visited.get(i)){
                    continue;
                }
                ArrayList<String> temp = new ArrayList<>(merge(connections, visited, ansList, i));
                Collections.sort(temp);
                holder.add(String.join(" ", temp));
            }
            ansList.clear();
            ansList.addAll(holder);
            Collections.sort(ansList);
        }
        return ansList.toArray(new String[0]);
    }

    public HashMap<Integer, ArrayList<Integer>> buildConnections(ArrayList<String> entry){
        HashMap<Integer, ArrayList<Integer>> connections = new HashMap<>();
        for (int i = 0; i < entry.size(); i++){
            connections.put(i, new ArrayList<>());
        }

        for (int i = 0; i < entry.size(); i++){
            for (int j = i + 1; j < entry.size(); j++){
                HashSet<String> check = new HashSet<>();
                check.addAll(Arrays.asList(entry.get(i).split(" ")));
                check.addAll(Arrays.asList(entry.get(j).split(" ")));
                if (check.size() <=  entry.get(i).split(" ").length + entry.get(j).split(" ").length - 2){
                    connections.get(i).add(j);
                    connections.get(j).add(i);
                }
            }
        }
        return connections;
    }

    public HashMap<Integer, Boolean> buildVisited(ArrayList<String> entry){
        HashMap<Integer, Boolean> visited = new HashMap<>();
        for (int i = 0; i < entry.size(); i++){
            visited.put(i, false);
        }
        return visited;
    }

    // Implementation of Depth First Search
    public HashSet<String> merge(HashMap<Integer, ArrayList<Integer>> connections, HashMap<Integer, Boolean> visited, ArrayList<String> entry, int current){
        if (visited.get(current)){
            return new HashSet<>();
        }
        visited.put(current, true);
        HashSet<String> res = new HashSet<>();
        res.addAll(Arrays.asList(entry.get(current).split(" ")));
        for (int connected : connections.get(current)){
            res.addAll(merge(connections, visited, entry, connected));
        }
        return res;
    }

    public boolean noMergeOpportunities(ArrayList<String> ans){
        for (int i = 0; i < ans.size(); i++){
            for (int j = i + 1; j < ans.size(); j++){
                HashSet<String> check = new HashSet<>();
                check.addAll(Arrays.asList(ans.get(i).split(" ")));
                check.addAll(Arrays.asList(ans.get(j).split(" ")));
                if (check.size() <=  ans.get(i).split(" ").length + ans.get(j).split(" ").length - 2){
                    return false;
                }
            }
        }
        return true;
    }
}

