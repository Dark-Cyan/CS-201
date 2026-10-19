import java.util.*;

import org.w3c.dom.Node;

public class AlphaLength {
    public ListNode create (String[] words) {
        HashMap<String, Integer> len = new HashMap<>();
        for (String word : words) len.putIfAbsent(word,word.length());
        ArrayList<Map.Entry<String, Integer>> s = new ArrayList<>(len.entrySet());
        Collections.sort(s,Map.Entry.comparingByKey());

        ListNode front = new ListNode(s.get(0).getValue());
        ListNode iterNode = front;
        for (int i = 1; i < s.size(); i++){
            iterNode.next = new ListNode(s.get(i).getValue());
            iterNode = iterNode.next;
        }
        return front;
    }
}
