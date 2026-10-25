public class DoubleList {
    public ListNode bigify(ListNode list) {
        ListNode iterNode = list;
        while (iterNode != null){
            ListNode insertNode = new ListNode(iterNode.info, iterNode.next);
            iterNode.next = insertNode;
            iterNode = iterNode.next.next;
        }
        return list;
    }
}
