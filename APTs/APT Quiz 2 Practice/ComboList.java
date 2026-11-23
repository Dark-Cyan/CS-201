public class ComboList {
    public ListNode combine(String[] list) {
        ListNode first = newList(list[0]);
        for (int i = 1; i < list.length; i++){
            ListNode ln = newList(list[i]);
            merge(first, ln);
        }
        return first;
    }

    public ListNode newList(String l){
        String[] nodes = l.split(",");
        if (nodes.length % 2 == 0){
            ListNode first = new ListNode(Integer.parseInt(nodes[0]));
            ListNode temp = first;
            for (int i = 1; i < nodes.length; i++){
                temp.next = new ListNode(Integer.parseInt(nodes[i]));
                temp = temp.next;
            }
            return first;
        } else {
            ListNode last = new ListNode(Integer.parseInt(nodes[nodes.length - 1]));
            ListNode temp = last;
            for (int i = nodes.length - 2; i >= 0; i--){
                temp.next = new ListNode(Integer.parseInt(nodes[i]));
                temp = temp.next;
            }
            return last;
        } 
    }

    public void merge(ListNode one, ListNode two){
        ListNode tail = one;
        while (tail.next != null){
            tail = tail.next;
        }
        tail.next = two;
    }
}
