import java.util.concurrent.Semaphore;

class Exp5 {
    // Shared resource
    static class SharedData {
        int data = 0;
    }

    static SharedData shared = new SharedData();

    // Semaphores for synchronization
    static Semaphore mutex = new Semaphore(1);    // To protect readCount
    static Semaphore wrt = new Semaphore(1);      // To control access to shared resource

    static int readCount = 0;  // Number of active readers

    // Reader Thread
    static class Reader extends Thread {
        private int readerId;

        Reader(int id) {
            this.readerId = id;
        }

        public void run() {
            try {
                // Entry section for reader
                mutex.acquire();
                readCount++;
                if (readCount == 1) wrt.acquire();  // First reader locks the writer
                mutex.release();

                // Reading section
                System.out.println("Reader " + readerId + " is READING. Data = " + shared.data);
                Thread.sleep(500);

                // Exit section
                mutex.acquire();
                readCount--;
                if (readCount == 0) wrt.release();  // Last reader releases writer lock
                mutex.release();

                System.out.println("Reader " + readerId + " has FINISHED reading.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Writer Thread
    static class Writer extends Thread {
        private int writerId;

        Writer(int id) {
            this.writerId = id;
        }

        public void run() {
            try {
                // Entry section for writer
                wrt.acquire();

                // Writing section
                shared.data++;
                System.out.println("Writer " + writerId + " is WRITING. New Data = " + shared.data);
                Thread.sleep(1000);

                // Exit section
                System.out.println("Writer " + writerId + " has FINISHED writing.");
                wrt.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Main Method
    public static void main(String[] args) {
        Reader r1 = new Reader(1);
        Reader r2 = new Reader(2);
        Writer w1 = new Writer(1);
        Reader r3 = new Reader(3);
        Writer w2 = new Writer(2);

        // Start threads in mixed order to simulate concurrency
        r1.start();
        w1.start();
        r2.start();
        w2.start();
        r3.start();
    }
}
