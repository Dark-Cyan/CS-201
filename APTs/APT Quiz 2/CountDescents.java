public class CountDescents {
    public int count(ListNode list) {
        if (list == null | list.next == null) return 0;
        int descents = (list.info > list.next.info) ? 1 : 0;// This was taught in class I better not get flagged
        return descents + count(list.next);
    }
}
