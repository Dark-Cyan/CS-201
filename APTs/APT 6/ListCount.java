public class ListCount {
    public int count (ListNode list) {
        int ans = 0;
        ListNode iterNode = list;
        while (iterNode != null){
            ans++;
            iterNode = iterNode.next;
        }
        return ans;
    }
}
