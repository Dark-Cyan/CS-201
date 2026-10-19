public class ListsEqual {
    public int equal (ListNode a1, ListNode a2) {
        ListNode iterNode1 = a1;
        ListNode iterNode2 = a2;
        while (iterNode1 != null || iterNode2 != null){
            if ((iterNode1 == null || iterNode2 == null) || (iterNode1.info != iterNode2.info)) return 0;
            iterNode1 = iterNode1.next;
            iterNode2 = iterNode2.next;
        }
        return 1;
    }
}
