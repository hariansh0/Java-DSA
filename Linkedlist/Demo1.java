package Linkedlist;

public class Demo1 {
    public static void recursiveTraversal(ListNode head) {
        if(head == null) {
            System.out.println("null");
            return;
        }
        System.out.print(head.val + " --> ");
        recursiveTraversal(head.next);
    }
    public static void main(String[] args) {
        ListNode l1 = new ListNode(10);
        ListNode l2 = new ListNode(20);
        ListNode l3 = new ListNode(30);
        ListNode l4 = new ListNode(40);
        ListNode l5 = new ListNode(50);

        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next = l5;

       // ListNode temp = l1;
      //  while (temp != null) {
            // System.out.println(temp.data);
           // System.out.print(temp.data + " --> ");
           // temp = temp.next;
   //     }
      //  System.out.println("null");
        recursiveTraversal(l1);
    }
}
