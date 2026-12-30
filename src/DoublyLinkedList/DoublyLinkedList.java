package DoublyLinkedList;

public class DoublyLinkedList<E> {
private Node<E> header;
private Node<E> trailer;
private int size=0;

public DoublyLinkedList() {
        header=new Node(null,null,null);
        trailer=new Node(header,null,null);
        header.setNext(trailer);
    }
public int size() {
        return size;
    }
public boolean isEmpty(){
        return size()==0;
    }
public E getFirst(){
    return header.getNext().getElement();
}
public E getLast(){
        return trailer.getPrev().getElement();
    }
private void addBetween(Node<E> p, E element ,Node<E> n){
    Node<E> newNode=new Node(p,element,n);
    p.setNext(newNode);
    n.setPrev(newNode);
    size++;
}
public void addFirst(E element){
    addBetween(header,element,header.getNext());
}
public void addLast(E element){
        addBetween(trailer.getPrev(),element,trailer);
    }
private E remove(Node<E> deletedNode){
    if(isEmpty())return null;
    E delete =deletedNode.getElement();
    Node<E> p =deletedNode.getPrev();
    Node<E> n=deletedNode.getNext();
    p.setNext(n);
    n.setPrev(p);
    size--;
    return delete;
}
public E removeFirst(){
    return remove(header.getNext());
}
public E removeLast(){
        return remove(trailer.getPrev());
    }
public void display(){
    if (!isEmpty()){
        System.out.print("null<--header<-->");
        Node<E> temp=header.getNext();
        while (temp!=trailer){
            System.out.print(temp.getElement()+"<-->");
            temp=temp.getNext();
        }
        System.out.println("trailer-->null");

    }
    else System.out.println("list is empty");
}
class Node<E>{
     private Node<E> prev;
     private E element;
     private Node<E> next;

     public Node(Node<E> prev, E element, Node<E> next) {
         this.prev = prev;
         this.element = element;
         this.next = next;
     }

     public Node<E> getPrev() {
         return prev;
     }

     public void setPrev(Node<E> prev) {
         this.prev = prev;
     }

     public E getElement() {
         return element;
     }

     public void setElement(E element) {
         this.element = element;
     }

     public Node<E> getNext() {
         return next;
     }

     public void setNext(Node<E> next) {
         this.next = next;
     }
 }

}
