class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        if (head.next==null){
            return null;
        }
        int size=0;
        while(temp!=null){
            temp=temp.next;
            size++;
        }
        if(n==size){
            return head.next;
        }
        int a=size-n;
        int i=1;
        temp=head;
        while(i<a){
            temp=temp.next;
            i++;
        }
        temp.next=temp.next.next;
        return head;   
    }
}