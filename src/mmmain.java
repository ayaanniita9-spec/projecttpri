public class mmmain {


        static int nextID = 101;

        // Create new job
        public static printjobs createJob(
                String name, String document, int pages) {

            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Student name cannot be empty");
            }

            if (document == null ||
                    document.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Document name cannot be empty");
            }

            if (pages <= 0) {
                throw new IllegalArgumentException(
                        "Pages must be positive");
            }

            String id = "J" + nextID++;

            return new printjobs(id, name, document, pages);
        }

        public static void main(String[] args) {

            CircularArray q =new CircularArray();


            // STEP 1
            System.out.println("STEP 1");

            System.out.println("Size: " + q.size());
            System.out.println("Empty: " + q.isEmpty());

            q.dequeue();

            // STEP 2
            System.out.println("\nSTEP 2");

            q.enqueue(createJob("Warsame",
                    "Assignment.docx", 5));

            q.enqueue(createJob("Ayaan",
                    "Report.pdf", 10));

            q.enqueue(createJob("Ahmed",
                    "Notes.docx", 3));

            q.enqueue(createJob("Fatima",
                    "Project.pdf", 8));

            System.out.println("Size: " + q.size());
            System.out.println("Full: " + q.isFull());
            System.out.println("Capacity: " + q.getCapacity());

            // STEP 3
            System.out.println("\nSTEP 3");

            System.out.println(q.dequeue());
            System.out.println(q.dequeue());

            System.out.println("Size: " + q.size());

            // STEP 4
            System.out.println("\nSTEP 4");

            q.enqueue(createJob("Hassan",
                    "Book.pdf", 6));

            q.enqueue(createJob("Maryan",
                    "Homework.docx", 4));

            System.out.println("Front: " + q.getFront());
            System.out.println("Rear: " + q.getRear());

            // STEP 5
            System.out.println("\nSTEP 5");

            q.enqueue(createJob("Abdi",
                    "Research.pdf", 12));

            System.out.println("Capacity: " + q.getCapacity());
            System.out.println("Size: " + q.size());

            q.displayAll();

            // STEP 6
            System.out.println("\nSTEP 6");

            q.displayAll();

            while (!q.isEmpty()) {
                System.out.println("Removed: " + q.dequeue());
            }

            System.out.println("Size: " + q.size());
            System.out.println("Empty: " + q.isEmpty());

            // STEP 7
            System.out.println("\nSTEP 7");

            q.expandCapacity();

            System.out.println("Capacity: " + q.getCapacity());
            System.out.println("Size: " + q.size());
        }
    }

