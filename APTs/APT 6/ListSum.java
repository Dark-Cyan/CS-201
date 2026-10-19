public class ListSum {
    public int sum(ListNode list, int thresh) {
        int ans = 0;
        ListNode iterNode = list;
        while (iterNode != null){
            if (iterNode.info > thresh) ans += iterNode.info;
            iterNode = iterNode.next;
        }
        return ans;
    }
}
