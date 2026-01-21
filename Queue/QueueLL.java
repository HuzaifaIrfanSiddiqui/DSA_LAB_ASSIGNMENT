public class LinkedListQueue {

    private Node front;
    private Node rear;

    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    void enqueue(int value) {
        Node node = new Node(value);

        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        System.out.println(value + " enqueued");
    }
    int dequeue() {
        if (front == null) {
            System.out.println("Queue underflow");
            return -1;
        }

        int removed = front.value;
        front = front.next;

        if (front == null)
            rear = null;

        return removed;
    }

    int peek() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }
        return front.value;
    }

    void display() {
        System.out.print("Queue: ");
        Node temp = front;

        while (temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    int findMin() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        int min = front.value;
        Node temp = front.next;

        while (temp != null) {
            if (temp.value < min)
                min = temp.value;
            temp = temp.next;
        }
        return min;
    }

    int findMax() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        int max = front.value;
        Node temp = front.next;

        while (temp != null) {
            if (temp.value > max)
                max = temp.value;
            temp = temp.next;
        }
        return max;
    }

    public static void main(String[] args) {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();

        System.out.println("Dequeued value: " + queue.dequeue());
        queue.display();

        System.out.println("Peek value: " + queue.peek());
        System.out.println("Minimum value: " + queue.findMin());
        System.out.println("Maximum value: " + queue.findMax());
    }
}
