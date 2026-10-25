public class SortedListRemoval {
    public ListNode uniqify(ListNode list){
        if (list == null) return list;
        ListNode iterNode = list;
        ListNode pastUnique = iterNode;
        while (iterNode != null){
            if (pastUnique.info != iterNode.info){
                pastUnique.next = iterNode;
                pastUnique = iterNode;
            }
            iterNode = iterNode.next;
        }
        pastUnique.next = null;
        return list;
    }
}
