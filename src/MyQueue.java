public class MyQueue {

    private BSTNode[] array;
    private int front;
    private int rear;
    private int size;

    public MyQueue(int capacity) {
        array = new BSTNode[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(BSTNode node) {
        rear++;
        array[rear] = node;
        size++;
    }

    public BSTNode dequeue() {
        BSTNode temp = array[front];
        front++;
        size--;
        return temp;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}