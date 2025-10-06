import java.util.LinkedList;
//LALO
public class LinkedStack<T> implements StackInterface<T> {
    LinkedList<T> myLL = new LinkedList<T>();


    @Override
    public void push(T item) {
        if(myLL.isEmpty()) {
            throw new EmptyStackException();
        }
        myLL.addFirst(item);
    }

    public T pop(){
        if(myLL.isEmpty()) {
            throw new EmptyStackException();
        }
        return myLL.removeFirst();
    }

    @Override
    public T peek() {
        return myLL.getFirst();
    }

    @Override
    public boolean isEmpty(){
        return size() == 0;
    }
    @Override
    public int size() {
        return myLL.size();
    }
    public void clear() {
        myLL.clear();
    }


}
