public class ListStretch {
    public ListNode stretch (ListNode list, int amount){
        ListNode iterNode = list;
        while (iterNode != null){
            for (int i = 1; i < amount; i++){
                ListNode insertNode = new ListNode(iterNode.info, iterNode.next);
                iterNode.next = insertNode;
                iterNode = iterNode.next;
            }
            iterNode = iterNode.next;
        }
        return list;
    }
}