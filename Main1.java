 class Main1 {
    public static void main(String[] args) {

        Queue q = new Queue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.display();

        System.out.println("Contains 30? " + q.contains(30));
        System.out.println("Contains 99? " + q.contains(99));

        q.dequeue();
        q.dequeue();
        
        q.display();
    }
}

class Queue {

    int[] a;
    int first;
    int last;
    int size;
    int capacity;

    // Constructor
    Queue(int capacity) {
        this.capacity = capacity;
        a = new int[capacity];
        first = 0;
        last = -1;
        size = 0;
    }

    // Enqueue
    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        last++;
        a[last] = data;
        size++;
    }

    // Dequeue
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Removed: " + a[first]);
        first++;
        size--;
    }

    // Is Empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Is Full
    public boolean isFull() {
        return last == capacity - 1;
    }

    // Display
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue: ");
        for (int i = first; i <= last; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    // Contains
    public boolean contains(int target) {
        for (int i = first; i <= last; i++) {
            if (a[i] == target) {
                return true;
            }
        }
        return false;
    }
    
}
