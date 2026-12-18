public class CircularArray {
    printjobs[] queue;
        int front;
        int size;
        int capacity;

        // Constructor
        public CircularArray() {

            capacity = 4;
            queue = new printjobs[capacity];

            front = 0;
            size = 0;
        }

        // Check empty
        public boolean isEmpty() {
            return size == 0;
        }

        // Check full
        public boolean isFull() {
            return size == capacity;
        }

        // Return size
        public int size() {
            return size;
        }

        // Enqueue
        public void enqueue(printjobs job) {

            if (isFull()) {
                expandCapacity();
            }

            int rear = (front + size) % capacity;

            queue[rear] = job;

            size++;
        }

        // Dequeue
        public printjobs dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return null;
            }

            printjobs removed = queue[front];

            queue[front] = null;

            front = (front + 1) % capacity;

            size--;

            return removed;
        }

        // Display all jobs
        public void displayAll() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return;
            }

            for (int i = 0; i < size; i++) {

                int index = (front + i) % capacity;

                System.out.println(queue[index]);
            }
        }

        // Expand capacity
        public void expandCapacity() {

            printjobs[] newQueue =
                    new printjobs[capacity * 2];

            for (int i = 0; i < size; i++) {

                newQueue[i] =
                        queue[(front + i) % capacity];
            }

            queue = newQueue;

            capacity = capacity * 2;

            front = 0;
        }

        // Get front
        public int getFront() {
            return front;
        }

        // Get rear
        public int getRear() {

            if (isEmpty()) {
                return -1;
            }

            return (front + size - 1) % capacity;
        }

        // Get capacity
        public int getCapacity() {
            return capacity;
        }
    }

