public class MergeLists {
    public ListNode weave (ListNode a, ListNode b) {
        ListNode first = a;
        while (a.next != null || b.next != null){
            ListNode tempA = a.next;
            ListNode tempB = b.next;
            a.next = b;
            b.next = tempA;
            a = tempA;
            b = tempB;
        }
        a.next = b;
        return first;
    }
}