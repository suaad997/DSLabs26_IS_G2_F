package CircularLinkedLIst;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(3);
        clist.addFirst(2);
        clist.addLast(5);
        clist.addLast(9);
        clist.addLast(8);  //         3 1 5  9
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());//3
        System.out.println(clist.getLast());//9
        clist.display();  //3-->1-->5-->9-->go first 3
        clist.rotate();
        clist.display();//1-->5-->9-->3-->go first 1


    }
}
