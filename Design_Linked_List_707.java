public class Design_Linked_List_707 {
    static class MyLinkedList {
        class Node{
            int val;
            Node next;

            Node(int val){
                this.val = val;
                this.next = null;
            }
        }
        Node head;
        Node tail;
        int size;

        public MyLinkedList() {
            head = null;
            tail = null;
            size = 0;
        }
    
        public int get(int index) {
            if (index < 0 || index >= size) return -1;

            Node temp = head;
            int i = 0;
            if(index==0){
                return head.val;
            }
            while(i<index){
                temp = temp.next;
                i++;
            }
            return temp.val;
        }
    
        public void addAtHead(int val) {
            Node node = new Node(val);
            if(head==null){
                head = tail = node;
            }
            else{
                node.next = head;
                head = node;
            }
            size++;
        }
    
        public void addAtTail(int val) {
            Node node = new Node(val);
            if(head==null){
                head = tail = node;
            }
            else{
                tail.next = node;
                tail = node;
            }
            size++;
        }
    
        public void addAtIndex(int index, int val) {
            if(index<0 || index>size){
                return;
            }
            else if(index==0){
                addAtHead(val);
                return;
            }
            else if(index==size){
                addAtTail(val);
                return;
            }
            else{
                Node node = new Node(val);
                Node temp = head;
                int i = 0;
                while (i<index-1){
                    temp = temp.next;
                    i++;
                }
                node.next = temp.next;
                temp.next = node;
                size++;
            }
        }
    
        public void deleteAtIndex(int index) {
            if(index<0 || index>=size) return;
            else if(index == 0){
                head = head.next;
            }
            else if(index == size-1){
                Node temp = head;
                while(temp.next!=tail) {
                    temp = temp.next;
                }
                temp.next = null;
                tail = temp;
            }
            else{
                Node temp = head;
                int i = 1;
                while(i<index){
                    temp = temp.next;
                    i++;
                }
                temp.next = temp.next.next;
            }
            size--;
        }
 
        public static void main(String[] args){
            MyLinkedList list = new MyLinkedList(); //MyLinkedList is a non-static inner class, main() is static. A static method cannot directly create an object of a non-static inner class hence, we added 'static' word infront of 'class MyLinkedList' (LINE 2).
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */
