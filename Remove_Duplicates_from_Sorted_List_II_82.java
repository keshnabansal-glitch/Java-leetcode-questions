
public class Remove_Duplicates_from_Sorted_List_II_82{
     public class ListNode {
     int val;
     ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
 
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null){ return null; }

        ListNode temp = new ListNode(0);
        temp.next = head;
        ListNode prev = temp;     
        while(head!=null){  
            if(head.next!=null && head.val==head.next.val){
                while(head.next!=null && head.val==head.next.val){
                    head=head.next;
                }
                prev.next = head.next;
            }
            else{
                prev = prev.next;
            }
            head=head.next;
        }
        return temp.next;
    }
}
}