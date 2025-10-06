import java.lang.reflect.Array;

public class ArrayStack<T> implements StackInterface<T>{
    int top = -1;
    int bottom = -1;
    int size = 0;
    Class<T> componentType;
    T[] myArray;

    public ArrayStack(Class<T> componentType){
        this.componentType = componentType;
        myArray = (T[]) Array.newInstance(componentType,10);
        this.bottom = 0;
        this.top = 0;

    }

    private void doubleArray(){
        if (size() <= 0) {
            throw new IllegalArgumentException();
        }
        T[]myArray2 = (T[]) Array.newInstance(componentType, myArray.length * 2);
        for (int i = 0; i < size; i++) {
            myArray2[i] = myArray[(top + i) % myArray.length];
        }
        myArray = myArray2;
        bottom = size;
        top = 0;

    }

    public void push(T item) {
        if (top + 1 == myArray.length) {
            doubleArray();
        }
        top = top + 1;
        size++;
        myArray[top] = item;

        /*
            see what next index will be if item is added
            top = rear + 1
         */
    }

    @Override
    public T pop() {
        if(isEmpty()){
            throw new EmptyQueueException();
        }
        T currentVal = myArray[top];
        myArray[top] = null;
        top = top - 1;
        size--;
        return currentVal;
    }

    @Override
    public T peek() {
        //checks empty list for peek
        if (isEmpty()){
            throw new EmptyStackException();
        }
        return myArray[top];
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        //used for bc was easier than while this time
        for (int i = bottom; i <= top; i++){
            myArray[i] = null;
        }
        top = -1;

    }
    //LinkedList<String> myLL = new LinkedList<>();

}
