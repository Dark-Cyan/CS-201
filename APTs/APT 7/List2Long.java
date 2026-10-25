public class List2Long {
    public long convert(ListNode list) {
        long ans = 0;
        ListNode i = list;
        while (i != null){
            ans *= 10;
            ans += i.info;
            i = i.next;
        }
        return ans; 
    }
}