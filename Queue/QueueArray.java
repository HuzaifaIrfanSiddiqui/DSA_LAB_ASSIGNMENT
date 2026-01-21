public class ArrayQueue {

    private int[] data;
    private int size;
    private int front;
    private int rear;

    ArrayQueue(int capacity) {
        data = new int[capacity];
        size = 0;
        front = 0;
        rear = -1;
    }

    void enqueue(int value) {
        if (size == data.length)
            expand();

        data[++rear] = value;
        size++;
        System.out.println(value + " enqueued");
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue underflow");
            return -1;
        }

        int removed = data[front];

        for (int i = 0; i < rear; i++)
            data[i] = data[i + 1];

        rear--;
        size--;
        return removed;
    }

    int peek() {
        return isEmpty() ? -1 : data[front];
    }

    boolean isEmpty() {
        return size == 0;
    }

    private void expand() {
        int[] temp = new int[data.length * 2];

        for (int i = 0; i < size; i++)
            temp[i] = data[i];

        data = temp;
        System.out.println("Resized to: " + data.length);
    }

    int findMin() {
        if (isEmpty())
            return -1;

        int min = data[0];
        for (int i = 1; i <= rear; i++)
            if (data[i] < min)
                min = data[i];

        return min;
    }

    int findMax() {
        if (isEmpty())
            return -1;

        int max = data[0];
        for (int i = 1; i <= rear; i++)
            if (data[i] > max)
                max = data[i];

        return max;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");
        for (int i = 0; i <= rear; i++)
            System.out.print(data[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();

        queue.enqueue(40);
        queue.display();

        System.out.println("Peek element: " + queue.peek());
        System.out.println("Minimum element: " + queue.findMin());
        System.out.println("Maximum element: " + queue.findMax());
    }
}
