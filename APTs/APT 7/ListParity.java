public class ListParity {
    public int count (ListNode list){
        // Recursively
        return countHelper(list, 0);
    }

    public int countHelper (ListNode list, int count){
        if (list == null) return 0;
        return ((count + 1) % 2) * list.info + countHelper(list.next, count+1);
    }
}