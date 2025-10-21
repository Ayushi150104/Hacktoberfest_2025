class Solution {
    public ListNode mergeTwoLists(ListNode a, ListNode b) {
        ListNode c = new ListNode(100);
        ListNode temp = c;
        while (a != null && b != null) {
            if (a.val < b.val) {
                temp.next = a;
                a = a.next;
                temp = temp.next;
            } else {
                temp.next = b;
                b = b.next;
                temp = temp.next;
            }
        }
        if (a == null) {
            temp.next = b;
        }
        else if (b == null) {
            temp.next = a;
        }
        return c.next;
    }
}
