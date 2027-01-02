class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy=new ListNode();
        dummy.next=head;
        ListNode temp=dummy;
        while(temp.next!=null && temp.next.next!=null){
            ListNode a = temp.next;
            ListNode b=a.next;
            a.next=b.next;
            b.next=a;
            temp.next=b;
            temp=a;
        }
        return dummy.next;
        
    }
}