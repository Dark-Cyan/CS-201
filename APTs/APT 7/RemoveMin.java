public class RemoveMin {
    public ListNode remove (ListNode list) {
        // Locate Minimum Value
        int min = Integer.MAX_VALUE;
        int minIndex = 0;
        int index = 0;
        ListNode iterNode = list;
        while (iterNode != null){
            if (iterNode.info < min){
                min = iterNode.info;
                minIndex = index;
            }
            iterNode = iterNode.next;
            index++;
        }

        // Remove Minimum Value
        iterNode = list;
        if (minIndex == 0){
            return list.next;
        }
        for (int i = 0; i < minIndex - 1; i++){
            iterNode = iterNode.next;
        }
        iterNode.next = iterNode.next.next;
        return list;
    }
}
