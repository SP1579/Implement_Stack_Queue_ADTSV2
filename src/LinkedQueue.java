import java.util.LinkedList;
//FIFO
public class LinkedQueue<T> implements QueueInterface<T>{
    LinkedList<T> myLLQ = new LinkedList<T>();

    @Override
    public void enqueue(T item) {
        myLLQ.addLast(item);
    }

    @Override
    public T dequeue() {
        if(myLLQ.isEmpty()) {
            throw new EmptyQueueException();
        }
        return myLLQ.removeLast();

    }

    @Override
    public T front() {
        if(myLLQ.isEmpty()) {
            throw new EmptyQueueException();
        }
        return myLLQ.getLast();
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int size() {
        return myLLQ.size();
    }

    @Override
    public void clear() {
        myLLQ.clear();

    }
}
