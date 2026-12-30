package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(2);
        dlist.addFirst(1);
        dlist.addLast(7);
        dlist.addLast(4);
        dlist.addLast(9);
        dlist.addFirst(6);  //       1 2 7 4
        dlist.removeFirst();
        dlist.removeLast();
        System.out.println(dlist.getFirst());//1
        System.out.println(dlist.getLast());//4
        dlist.display();//null<--header<-->1<-->2<-->7<-->4<-->trailer-->null

    }
}
