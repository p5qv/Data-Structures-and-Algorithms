package Stack;

import SinglyLinkedList.SinglyLinkedList;

import java.util.LinkedList;

public class LinkedStack<E> implements Stack<E> {
    //LinkedList<E> s=new LinkedList<>();
    SinglyLinkedList<E> slist =new SinglyLinkedList<E>();
    @Override
    public void push(E data) {
        slist.addFirst(data);
    }

    @Override
    public E top() {
        return slist.getFirst();
    }

    @Override
    public E pop() {
        return slist.removeFirst();
    }

    @Override
    public int size() {
        return slist.size();
    }

    @Override
    public boolean isEmpty() {
        return slist.isEmpty();
    }
    public void display(){
      slist.display2();
    }
}
