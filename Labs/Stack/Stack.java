package Stack;

public interface Stack<E> {
    public void push(E data);
    public E top();
    public E pop();
    public int size();
    public boolean isEmpty();

}
