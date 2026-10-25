public class ListLastFirst {
    public ListNode move(ListNode list) {
        // Edge Case Checks
        if (list == null){
            return null;
        } else if (list.next == null){
            return list;
        }

        ListNode secondLast = list;
        while (secondLast != null && secondLast.next != null && secondLast.next.next != null){ // Short-Circuit Evaluation
            secondLast = secondLast.next;
        }
        ListNode last = secondLast.next;
        last.next = list;
        secondLast.next = null;
        return last;
    }
}