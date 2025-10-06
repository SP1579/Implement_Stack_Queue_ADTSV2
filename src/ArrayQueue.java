import java.lang.reflect.Array;

public class ArrayQueue<T> implements QueueInterface<T>{
    int front = -1;
    int rear = -1;
    int size = 0;
    Class<T> componentType;
    T[] myArray;

    public ArrayQueue(Class<T> componentType){
        this.componentType = componentType;
        myArray = (T[]) Array.newInstance(componentType,10);
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }



    @Override
    public void enqueue(T item) {
        if (size == myArray.length){
            doubleArray();
        }
        myArray[rear] = item;
        rear = (rear + 1) % myArray.length;
        size++;

    }

    @Override
    public T dequeue() {
        if(isEmpty()){
            throw new EmptyQueueException();
        }
        T frontVal = myArray[front];
        myArray[front] = null; // avoid loitering
        front = (front + 1) % myArray.length;
        size--;
        return frontVal;
    }

    @Override
    public T front() {
        if (isEmpty()){
            throw new EmptyQueueException();
        }
        return myArray[front];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        if (size > 0) {
            int currentIndex = front;

            for (int i = 0; i < size; i++) {
                myArray[currentIndex] = null;
                // Advance one slot with wrap-around using modulo.
                currentIndex = (currentIndex + 1) % myArray.length;
            }
        }
        front = 0;
        rear = 0;
        size = 0;
    }

    private void doubleArray(){
        if (size() <= 0) {
            throw new IllegalArgumentException();
        }
        T[]myArray2 = (T[]) Array.newInstance(componentType, myArray.length * 2);
        rear = size;
        front = 0;
        myArray = myArray2;

    }
}
