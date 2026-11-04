package Linkedlist;

public class Demo2 {
    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList(); // Apni banai hui MyLinkedList class ka Object banana
        // LinkedList<Integer> list = new LinkedList<>();
        list.add(89);
        list.add(45);
        list.add(23);
        System.out.println(list);
        list.addFirst(76);
        System.out.println(list);
        list.add(2, 100);
        System.out.println(list);

        // Remove First, Last and at any particular Index
        System.out.println(list.removeFirst());
        System.out.println(list);
        System.out.println(list.removeLast());
        System.out.println(list);

        // Here 2 elements are removed.
        // [89,100,45] --> Left
        System.out.println(list.remove(1));
        System.out.println(list);
        System.out.println(list.removeFirst());
        System.out.println(list.removeFirst());
        System.out.println(list.removeFirst());
        list.add(90);
        System.out.println(list);


    }
}
